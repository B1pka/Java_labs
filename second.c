#include <unistd.h>

void ft_putchar(char c)
{
	write(1, &c, 1);
}

int main()
{
	char a;
	char z;
	
	a =	'a';
	z =	'z';

	while(a <= z)
	{
		ft_putchar(a);
		a++;
	}
}
