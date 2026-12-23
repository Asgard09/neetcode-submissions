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

        # decode_strs.append(s[start:end])
        while i < len(s):
            start = s.find('#', i)
            length = int(s[i:start])
            start += 1
            end = start + length

            decode_strs.append(s[start:end])
            i = end

        return decode_strs
            