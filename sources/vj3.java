// default package

import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vj3 extends z49 {
    public final /* synthetic */ byte f0 = 1;
    public final /* synthetic */ Object g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj3(f7c f7cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = f7cVar;
    }

    @Override // z49
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((ql3) obj).a.getViewOffset();
            default:
                return ((f7c) obj).O.m3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj3(String str, String str2, ql3 ql3Var) {
        super(str, str2);
        this.g0 = ql3Var;
    }
}
