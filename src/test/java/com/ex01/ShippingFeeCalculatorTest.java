package com.ex01;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {
    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    @DisplayName("Cân nặng <= 1kg và khoảng cách < 10km thì chỉ tính phí cơ bản 50.000")
    void calculateFee_weightLessThanOrEqualOneAndDistanceLessThanTen_shouldReturnBaseFee() {
        double fee = calculator.calculateFee(1.0, 5.0);

        assertThat(fee).isEqualTo(50000);
    }

    @Test
    @DisplayName("Cân nặng số nguyên > 1kg và khoảng cách từ 10km đến dưới 50km")
    void calculateFee_integerWeightGreaterThanOneAndDistanceBetweenTenAndFifty_shouldCalculateCorrectly() {
        double fee = calculator.calculateFee(3.0, 20.0);

        // Weight: 50.000 + 2 * 10.000 = 70.000
        // Distance: 20 * 5.000 = 100.000
        // Total: 170.000
        assertThat(fee).isEqualTo(170000);
    }

    @Test
    @DisplayName("Cân nặng số lẻ 1.5kg và khoảng cách >= 50km phải làm tròn phần kg phát sinh lên")
    void calculateFee_decimalWeightOnePointFiveAndDistanceGreaterThanFifty_shouldRoundWeightUp() {
        double fee = calculator.calculateFee(1.5, 60.0);

        // Weight: 50.000 + ceil(0.5) * 10.000 = 60.000
        // Distance: 60 * 4.000 = 240.000
        // Total: 300.000
        assertThat(fee).isEqualTo(300000);
    }

    @Test
    @DisplayName("Cân nặng số lẻ 2.3kg phải làm tròn phần kg phát sinh lên")
    void calculateFee_decimalWeightTwoPointThree_shouldRoundWeightUp() {
        double fee = calculator.calculateFee(2.3, 55.0);

        // Weight: 50.000 + ceil(1.3) * 10.000 = 70.000
        // Distance: 55 * 4.000 = 220.000
        // Total: 290.000
        assertThat(fee).isEqualTo(290000);
    }

    @Test
    @DisplayName("Khoảng cách đúng 10km phải tính theo mức 5.000/km")
    void calculateFee_distanceExactlyTen_shouldUseFiveThousandPerKm() {
        double fee = calculator.calculateFee(1.0, 10.0);

        // Weight: 50.000
        // Distance: 10 * 5.000 = 50.000
        // Total: 100.000
        assertThat(fee).isEqualTo(100000);
    }

    @Test
    @DisplayName("Khoảng cách đúng 50km phải tính theo mức 4.000/km")
    void calculateFee_distanceExactlyFifty_shouldUseFourThousandPerKm() {
        double fee = calculator.calculateFee(1.0, 50.0);

        // Weight: 50.000
        // Distance: 50 * 4.000 = 200.000
        // Total: 250.000
        assertThat(fee).isEqualTo(250000);
    }

    @Test
    @DisplayName("Cân nặng <= 0 thì ném IllegalArgumentException")
    void calculateFee_invalidWeight_shouldThrowException() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }

    @Test
    @DisplayName("Khoảng cách <= 0 thì ném IllegalArgumentException")
    void calculateFee_invalidDistance_shouldThrowException() {
        assertThatThrownBy(() -> calculator.calculateFee(1, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}