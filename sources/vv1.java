// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv1 implements ResultCallback, md {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vv1(zv1 zv1Var, h14 h14Var, boolean z, ml7 ml7Var, int i) {
        this.c = zv1Var;
        this.d = h14Var;
        this.b = z;
        this.e = ml7Var;
        this.a = i;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        qa4 qa4Var = (qa4) this.c;
        ma4 ma4Var = (ma4) this.d;
        s87 s87Var = (s87) this.e;
        if (ma4Var.getText().toString().length() > this.a) {
            ol.A3(ma4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ma4Var.getText()};
        tL_textWithEntities.entities = gw6.d0(qa4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        qa4Var.a(s87Var, tL_textWithEntities, this.b);
        pdVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        zv1 zv1Var = (zv1) this.c;
        h14 h14Var = (h14) this.d;
        ml7 ml7Var = (ml7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((l1d) pair.second).a;
            h14 h14Var2 = zv1Var.f;
            if (h14Var2 == null || longValue != h14Var2.h(zv1Var.q ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = zv1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = h14Var.j(this.b ? 1 : 0).settings.intensity;
            ml7Var.F = ((l1d) pair.second).b;
            ml7Var.h();
            long j = zv1Var.G.qb;
            if (ml7Var.F != null) {
                ml7Var.G = new Random(j).nextInt(ml7Var.F.size());
                ml7Var.h();
            }
            ml7Var.u(i, bitmap);
            ml7Var.v(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            zv1Var.i = ofFloat;
            ofFloat.addUpdateListener(new uv1(ml7Var, (byte) 2));
            zv1Var.i.setDuration(250L);
            zv1Var.i.start();
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ vv1(qa4 qa4Var, ma4 ma4Var, int i, s87 s87Var, boolean z) {
        this.c = qa4Var;
        this.d = ma4Var;
        this.a = i;
        this.e = s87Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
