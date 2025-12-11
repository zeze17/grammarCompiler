; --- Inicio LLVM IR ---
declare i32 @printf(i8*, ...)
@.strInt = private unnamed_addr constant [4 x i8] c"%d\0A\00"
@.strNL = private unnamed_addr constant [2 x i8] c"\0A\00"
@.str1 = private unnamed_addr constant [12 x i8] c"Edad valida\00"
@.str2 = private unnamed_addr constant [15 x i8] c"Edad no valida\00"

define i32 @main() {
  %edad = alloca i32
  store i32 25, i32* %edad
  %min = alloca i32
  store i32 18, i32* %min
  %max = alloca i32
  store i32 65, i32* %max
  %t1 = load i32, i32* %edad
  %t2 = load i32, i32* %min
  %t3 = icmp sge i32 %t1, %t2
  %t4 = load i32, i32* %edad
  %t5 = load i32, i32* %max
  %t6 = icmp sle i32 %t4, %t5
  %t7 = and i1 %t3, %t6
  br i1 %t7, label %L1, label %L2
  L1:
  call i32 (i8*, ...) @printf(i8* getelementptr inbounds ([12 x i8], [12 x i8]* @.str1, i32 0, i32 0))
  call i32 (i8*, ...) @printf(i8* getelementptr inbounds ([2 x i8], [2 x i8]* @.strNL, i32 0, i32 0))
  br label %L3
  L2:
  call i32 (i8*, ...) @printf(i8* getelementptr inbounds ([15 x i8], [15 x i8]* @.str2, i32 0, i32 0))
  call i32 (i8*, ...) @printf(i8* getelementptr inbounds ([2 x i8], [2 x i8]* @.strNL, i32 0, i32 0))
  br label %L3
  L3:
  ret i32 0
}
