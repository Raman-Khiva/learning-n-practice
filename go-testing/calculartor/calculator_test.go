package calculator

import "testing"

func TestAdd(t *testing.T) {
	a := 3
	b := 6

	expected := a + b
	result := Add(a, b)

	if expected != result {
		t.Errorf("Expected %d, but found %d", expected, result)
	}

}

func TestMultiply(t *testing.T) {
	tests := []struct {
		a int
		b int
	}{
		{2, 3},
		{2, 4},
		{3, 4},
		{4, 5},
	}

	for _, tt := range tests {

		expected := tt.a * tt.b
		result := Multiply(tt.a, tt.b)

		if expected != result {
			t.Errorf("Expected %d, but found %d", expected, result)
		}

	}
}

func FuzzAdd(f *testing.F) {
	f.Add(10, 23)

	f.Fuzz(func(t *testing.T, a int, b int) {
		result := Add(a, b)

		if result-a != b {
			t.Errorf("Unexpected Result")
		}
	})
}

func BenchmarkAdd(b *testing.B) {
	for i := 0; i < b.N; i++ {
		Add(20, 25)
	}
}
