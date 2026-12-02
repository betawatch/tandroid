// default package

import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vj3 extends q39 {
    public final /* synthetic */ byte f0 = 0;
    public final /* synthetic */ Object g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj3(r5c r5cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = r5cVar;
    }

    @Override // q39
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((ql3) obj).a.getViewOffset();
            default:
                return ((r5c) obj).O.m3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj3(String str, String str2, ql3 ql3Var) {
        super(str, str2);
        this.g0 = ql3Var;
    }
}
