// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w7 extends ms4 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ViewGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w7(ViewGroup viewGroup, byte b) {
        super(false);
        this.e = b;
        this.f = viewGroup;
    }

    @Override // kfa
    public final CharSequence d() {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return n6b.a(((x7) viewGroup).getSpeed()) + "x  " + on6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                mfa mfaVar = ((nfa) viewGroup).y;
                if (mfaVar != null) {
                    return mfaVar.getContentDescription();
                }
                return null;
        }
    }

    @Override // ms4
    public final float h() {
        switch (this.e) {
            case 0:
                return 0.2f;
            case 1:
            default:
                return super.h();
            case 2:
                int g0 = ((nfa) this.f).y.g0();
                if (g0 > 0) {
                    return 1.0f / g0;
                }
                return 0.05f;
        }
    }

    @Override // ms4
    public final float i() {
        switch (this.e) {
            case 0:
                return 3.0f;
            default:
                return super.i();
        }
    }

    @Override // ms4
    public final float j() {
        switch (this.e) {
            case 0:
                return 0.2f;
            default:
                return super.j();
        }
    }

    @Override // ms4
    public final float k() {
        float f;
        int i;
        int i2;
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return ((x7) viewGroup).getSpeed();
            case 1:
                bf2 bf2Var = (bf2) viewGroup;
                qe2 qe2Var = bf2Var.J4;
                if (bf2Var.W5.N3()) {
                    f = qe2Var.b;
                    i = qe2Var.f;
                    i2 = jfa.E;
                } else {
                    if (!ug7.W4(bf2Var.W5.k)) {
                        if (bf2Var.W5.l4()) {
                            return bf2Var.W5.b0;
                        }
                        return 0.0f;
                    }
                    if (bf2Var.I4) {
                        qfa qfaVar = bf2Var.K4;
                        return qfaVar.a / qfaVar.g;
                    }
                    f = qe2Var.b;
                    i = qe2Var.f;
                    i2 = jfa.E;
                }
                return f / (i - i2);
            default:
                return ((nfa) viewGroup).getProgress();
        }
    }

    @Override // ms4
    public final void l(float f) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                ((x7) viewGroup).e(true, f);
                break;
            case 1:
                bf2 bf2Var = (bf2) viewGroup;
                qfa qfaVar = bf2Var.K4;
                qe2 qe2Var = bf2Var.J4;
                if (bf2Var.W5.N3()) {
                    qe2Var.g(f);
                } else if (ug7.W4(bf2Var.W5.k)) {
                    if (bf2Var.I4) {
                        qfaVar.f(false, f);
                    } else {
                        qe2Var.g(f);
                    }
                } else if (bf2Var.W5.l4()) {
                    if (bf2Var.I4) {
                        if (qfaVar != null) {
                            qfaVar.f(false, f);
                        }
                    } else if (qe2Var != null) {
                        qe2Var.g(f);
                    }
                    bf2Var.W5.b0 = f;
                }
                bf2Var.e(f);
                bf2Var.invalidate();
                break;
            default:
                nfa nfaVar = (nfa) viewGroup;
                nfaVar.x = true;
                nfaVar.setProgress(f);
                nfaVar.f(true, f);
                nfaVar.x = false;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(nfa nfaVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = nfaVar;
    }
}
