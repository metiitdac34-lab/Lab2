
    .include "common.i"
    .start
    GetInt askm
    mov rbx, rax


    GetInt askc
    mov r8, rax

    GetInt aska
    mov r9, rax


    mov rax, rbx
    mul r8
    mul r9

    mov rcx,100
    div rcx
                                                                                                                                                                                                                                                                                                                                
    PutStr tell
    PutInt
    .stop


askm: .string "Enter principal amount\n"
aska: .string "Enter roi\n"
askc    : .string "Enter years\n"
tell: .string "the value is:"  
    .end

