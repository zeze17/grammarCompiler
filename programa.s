	.def	@feat.00;
	.scl	3;
	.type	0;
	.endef
	.globl	@feat.00
.set @feat.00, 0
	.file	"programa.ll"
	.def	main;
	.scl	2;
	.type	32;
	.endef
	.text
	.globl	main                            # -- Begin function main
	.p2align	4
main:                                   # @main
.seh_proc main
# %bb.0:
	subq	$56, %rsp
	.seh_stackalloc 56
	.seh_endprologue
	movl	$25, 52(%rsp)
	movl	$18, 48(%rsp)
	movl	$65, 44(%rsp)
	movl	52(%rsp), %eax
	cmpl	48(%rsp), %eax
	setge	%al
	movl	52(%rsp), %ecx
	cmpl	44(%rsp), %ecx
	setle	%cl
	andb	%cl, %al
	testb	$1, %al
	jne	.LBB0_1
	jmp	.LBB0_2
.LBB0_1:                                # %L1
	leaq	.L.str1(%rip), %rcx
	callq	printf
	leaq	.L.strNL(%rip), %rcx
	callq	printf
	jmp	.LBB0_3
.LBB0_2:                                # %L2
	leaq	.L.str2(%rip), %rcx
	callq	printf
	leaq	.L.strNL(%rip), %rcx
	callq	printf
.LBB0_3:                                # %L3
	xorl	%eax, %eax
	addq	$56, %rsp
	retq
	.seh_endproc
                                        # -- End function
	.section	.rdata,"dr"
.L.strInt:                              # @.strInt
	.asciz	"%d\n"

.L.strNL:                               # @.strNL
	.asciz	"\n"

.L.str1:                                # @.str1
	.asciz	"Edad valida"

.L.str2:                                # @.str2
	.asciz	"Edad no valida"

	.addrsig
	.addrsig_sym printf
