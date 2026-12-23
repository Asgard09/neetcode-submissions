class Solution:

    def encode(self, strs: List[str]) -> str:
        encode_str = ''
        for s in strs:
            encode_str += str(len(s)) + '#' + s
        print(encode_str)
        return encode_str 

    def decode(self, s: str) -> List[str]:
        decode_strs = []
        i = 0

        while i < len(s):
            digit_end = s.find('#', i)
            nums_digit = int(s[i:digit_end])
            i = digit_end + 1
            decode_strs.append(s[i:i+nums_digit])
            i += nums_digit

        return decode_strs
            