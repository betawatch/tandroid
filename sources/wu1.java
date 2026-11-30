// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.List;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu1 implements ResultCallback, fd {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wu1(av1 av1Var, qz3 qz3Var, boolean z, sj7 sj7Var, int i) {
        this.c = av1Var;
        this.d = qz3Var;
        this.b = z;
        this.e = sj7Var;
        this.a = i;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        av1 av1Var = (av1) this.c;
        qz3 qz3Var = (qz3) this.d;
        sj7 sj7Var = (sj7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((nzc) pair.second).a;
            qz3 qz3Var2 = av1Var.f;
            if (qz3Var2 == null || longValue != qz3Var2.h(av1Var.q ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = av1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = qz3Var.j(this.b ? 1 : 0).settings.intensity;
            List list = ((nzc) pair.second).b;
            sj7Var.R = list;
            long j = av1Var.G.qb;
            if (list != null) {
                sj7Var.S = new Random(j).nextInt(sj7Var.R.size());
            }
            sj7Var.r(i, bitmap);
            sj7Var.s(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            av1Var.i = ofFloat;
            ofFloat.addUpdateListener(new vu1(sj7Var, (byte) 2));
            av1Var.i.setDuration(250L);
            av1Var.i.start();
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        b94 b94Var = (b94) this.c;
        x84 x84Var = (x84) this.d;
        a77 a77Var = (a77) this.e;
        if (x84Var.getText().toString().length() > this.a) {
            hl.A3(x84Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {x84Var.getText()};
        tL_textWithEntities.entities = qu6.d0(b94Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        b94Var.a(a77Var, tL_textWithEntities, this.b);
        idVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ wu1(b94 b94Var, x84 x84Var, int i, a77 a77Var, boolean z) {
        this.c = b94Var;
        this.d = x84Var;
        this.a = i;
        this.e = a77Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
