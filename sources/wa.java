// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wa extends qfc {
    public final /* synthetic */ byte n3 = 3;
    public final /* synthetic */ Object o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(Context context, int i, rn8 rn8Var, ez8 ez8Var, ez8 ez8Var2, stb stbVar, sla slaVar) {
        super(context, i, 0, false, rn8Var, ez8Var, ez8Var2, stbVar, 3, 1);
        this.o3 = slaVar;
    }

    @Override // mc9
    public final boolean I0(float f) {
        switch (this.n3) {
            case 1:
                x22 x22Var = ((h32) this.o3).d;
                return f >= ((float) ((pl.M(30.0f) + x22Var.f3.b[0]) + (!x22Var.l1 ? x22Var.T.c : 0)));
            default:
                return super.I0(f);
        }
    }

    @Override // qfc
    public final void M1() {
        switch (this.n3) {
            case 1:
                h32 h32Var = (h32) this.o3;
                h32Var.d.q1(h32Var, 0);
                break;
        }
    }

    @Override // qfc
    public final void R1() {
        switch (this.n3) {
            case 2:
                pl.e0(((kgb) this.o3).b, new lm7(this, (byte) 2));
                break;
        }
    }

    @Override // mc9
    public final Integer a1(int i) {
        switch (this.n3) {
            case 2:
                return 0;
            default:
                return super.a1(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        db dbVar;
        switch (this.n3) {
            case 0:
                if (!canScrollVertically(1) && (dbVar = ((fb) this.o3).E) != null && dbVar.h) {
                    dbVar.d();
                    break;
                }
                break;
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.n3;
        Object obj = this.o3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                h32 h32Var = (h32) obj;
                h32Var.d.q1(h32Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((sla) obj).r();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((nfc) obj).c = -1;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(kgb kgbVar, Activity activity, int i, jn7 jn7Var, bq6 bq6Var, x73 x73Var) {
        super(activity, i, 0, false, jn7Var, bq6Var, null, x73Var, -1, 0);
        this.o3 = kgbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(fb fbVar, Activity activity, int i, c cVar, ua uaVar, qo5 qo5Var) {
        super(activity, i, 0, false, cVar, uaVar, null, qo5Var);
        this.o3 = fbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(h32 h32Var, Context context, int i, c cVar, b32 b32Var, b32 b32Var2, stb stbVar) {
        super(context, i, 0, false, cVar, b32Var, b32Var2, stbVar);
        this.o3 = h32Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(nfc nfcVar, nfc nfcVar2, aab aabVar, mfc mfcVar, mfc mfcVar2) {
        super(nfcVar2, aabVar, mfcVar, mfcVar2);
        this.o3 = nfcVar;
    }
}
