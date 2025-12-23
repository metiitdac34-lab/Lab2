section .data
    ask_msg db "Age: ",0
    ask_fmt db "%d",0
    out_msg db "Gift Amount: %d",10,0   ; print as integer for simplicity

section .bss
    age resd 1
    rate resd 1
    gift resd 1

section .text
    extern printf, scanf
    global main

main:
    ; Print "Age: "
    mov rdi, ask_msg
    xor eax, eax
    call printf

    ; Read age
    mov rdi, ask_fmt
    mov rsi, age
    xor eax, eax
    call scanf

    ; Load age
    mov eax, [age]

    ; if/else instead of switch
    cmp eax, 16
    je case16
    cmp eax, 18
    je case18
    cmp eax, 21
    je case21
    cmp eax, 50
    je case50
    jmp default_case

case16:
    mov dword [rate], 60
    jmp calc

case18:
    mov dword [rate], 75
    jmp calc

case21:
    mov dword [rate], 100
    jmp calc

case50:
    mov dword [rate], 150
    jmp calc

default_case:
    mov dword [rate], 50

calc:
    ; gift = age * rate
    mov eax, [age]
    imul eax, [rate]
    mov [gift], eax

    ; Print result
    mov rdi, out_msg
    mov esi, [gift]
    xor eax, eax
    call printf

    ; return 0
    xor eax, eax
    ret
