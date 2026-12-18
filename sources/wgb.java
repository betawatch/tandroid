// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wgb extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new wgb());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        xgb xgbVar = (xgb) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) zqcVar.H;
        t3b t3bVar = xgbVar.d;
        xf0 xf0Var = xgbVar.c;
        f6c f6cVar = xgbVar.b;
        TextView textView = xgbVar.f;
        TextView textView2 = xgbVar.e;
        TextView textView3 = xgbVar.h;
        TextView textView4 = xgbVar.n;
        long n = gl3.n(starsSubscription.peer);
        xgbVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i = xgbVar.a;
        if (n < 0) {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-n));
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.p(M0);
            xf0Var.g(M0, ld0Var);
            r = M0 != null ? M0.title : null;
            z2 = false;
        } else {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(n));
            ld0 ld0Var2 = new ld0((f6c) null);
            ld0Var2.q(X1);
            xf0Var.g(X1, ld0Var2);
            r = muc.r(X1);
            z2 = !muc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        t3bVar.l(y40.f(t3bVar, r, false, null, 0), false);
        if (TextUtils.isEmpty(starsSubscription.title)) {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                xy5 xy5Var = new xy5(14.0f, i, textView2);
                xy5Var.a(4.0f);
                xy5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(xy5Var, 0, 1, 33);
                xy5Var.b.c0(qy5.p(vid.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(y40.f(t3bVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        }
        textView.setTextSize(1, xgbVar.r ? 13.0f : 14.0f);
        if (starsSubscription.canceled || starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            textView.setText(on6.a0(null, null, j2 >= j ? 2131744508 : 2131744514, on6.u(j2, false)));
            textView3.setVisibility(8);
            m7c.X(textView4, j6c.fk, f6cVar);
            textView4.setText(on6.M0(starsSubscription.bot_canceled ? z3 ? 2131744499 : 2131744498 : 2131744497, null));
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 < j) {
                textView.setText(on6.a0(null, null, 2131744514, on6.u(j3, false)));
                textView3.setVisibility(8);
                wz8.y(textView4, j6c.fk, f6cVar, null, 2131744496);
            } else {
                textView.setText(on6.a0(null, null, 2131744501, on6.u(j3, false)));
                textView3.setVisibility(0);
                textView3.setText(fhb.j1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                m7c.X(textView4, j6c.t6, f6cVar);
                int i2 = starsSubscription.pricing.period;
                if (i2 == 2592000) {
                    textView4.setText(on6.M0(2131744580, null));
                } else if (i2 == 60) {
                    textView4.setText("per minute");
                } else if (i2 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        }
        xgbVar.s = z;
        xgbVar.setWillNotDraw(!z);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new xgb(i, f6cVar, context);
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        Object obj = zqcVar.H;
        if (!(obj instanceof TL_stars.StarsSubscription)) {
            return false;
        }
        Object obj2 = zqcVar2.H;
        if (obj2 instanceof TL_stars.StarsSubscription) {
            return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
        }
        return false;
    }
}
