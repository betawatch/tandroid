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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class x4b extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new x4b());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        y4b y4bVar = (y4b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) cecVar.H;
        ura uraVar = y4bVar.d;
        bf0 bf0Var = y4bVar.c;
        stb stbVar = y4bVar.b;
        TextView textView = y4bVar.f;
        TextView textView2 = y4bVar.e;
        TextView textView3 = y4bVar.h;
        TextView textView4 = y4bVar.n;
        long n = vh3.n(starsSubscription.peer);
        y4bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i = y4bVar.a;
        if (n < 0) {
            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-n));
            pc0 pc0Var = new pc0((stb) null);
            pc0Var.p(M0);
            bf0Var.g(M0, pc0Var);
            r = M0 != null ? M0.title : null;
            z2 = false;
        } else {
            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(n));
            pc0 pc0Var2 = new pc0((stb) null);
            pc0Var2.q(X1);
            bf0Var.g(X1, pc0Var2);
            r = mhc.r(X1);
            z2 = !mhc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        uraVar.l(a10.f(uraVar, r, false, null, 0), false);
        if (TextUtils.isEmpty(starsSubscription.title)) {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                mr5 mr5Var = new mr5(14.0f, i, textView2);
                mr5Var.a(4.0f);
                mr5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(mr5Var, 0, 1, 33);
                mr5Var.b.d0(er5.p(b4d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(a10.f(uraVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        }
        textView.setTextSize(1, y4bVar.r ? 13.0f : 14.0f);
        if (starsSubscription.canceled || starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            textView.setText(qf6.a0(null, null, j2 >= j ? 2131744625 : 2131744631, qf6.u(j2, false)));
            textView3.setVisibility(8);
            uub.X(textView4, wtb.nk, stbVar);
            textView4.setText(qf6.M0(starsSubscription.bot_canceled ? z3 ? 2131744616 : 2131744615 : 2131744614, null));
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 < j) {
                textView.setText(qf6.a0(null, null, 2131744631, qf6.u(j3, false)));
                textView3.setVisibility(8);
                op8.x(textView4, wtb.nk, stbVar, null, 2131744613);
            } else {
                textView.setText(qf6.a0(null, null, 2131744618, qf6.u(j3, false)));
                textView3.setVisibility(0);
                textView3.setText(f5b.b1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                uub.X(textView4, wtb.z6, stbVar);
                int i2 = starsSubscription.pricing.period;
                if (i2 == 2592000) {
                    textView4.setText(qf6.M0(2131744697, null));
                } else if (i2 == 60) {
                    textView4.setText("per minute");
                } else if (i2 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        }
        y4bVar.s = z;
        y4bVar.setWillNotDraw(!z);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new y4b(i, stbVar, context);
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        Object obj = cecVar.H;
        if (!(obj instanceof TL_stars.StarsSubscription)) {
            return false;
        }
        Object obj2 = cecVar2.H;
        if (obj2 instanceof TL_stars.StarsSubscription) {
            return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
        }
        return false;
    }
}
