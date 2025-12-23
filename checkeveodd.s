
 .include "common.i"
 .start
 GetInt askn

 mov rcx,2 

 div rcx

 mov rbx, rax
 cmp rbx, 0
 je isEven

PutStr oddmsg
jmp  done

isEven: 
  PutStr evemsg


 .stop


 askn .string "Enter number\n"
 tell: .string "the value is: \n"
 evemsg: .string " the number is even\n"
 oddmsg : .string "the number is odd\n"
 .end