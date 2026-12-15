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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x8b extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new x8b());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        y8b y8bVar = (y8b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) zhcVar.H;
        sva svaVar = y8bVar.d;
        mf0 mf0Var = y8bVar.c;
        rxb rxbVar = y8bVar.b;
        TextView textView = y8bVar.f;
        TextView textView2 = y8bVar.e;
        TextView textView3 = y8bVar.h;
        TextView textView4 = y8bVar.n;
        long n = ri3.n(starsSubscription.peer);
        y8bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i = y8bVar.a;
        if (n < 0) {
            TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-n));
            ad0 ad0Var = new ad0((rxb) null);
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
            r = M0 != null ? M0.title : null;
            z2 = false;
        } else {
            TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(n));
            ad0 ad0Var2 = new ad0((rxb) null);
            ad0Var2.q(X1);
            mf0Var.g(X1, ad0Var2);
            r = klc.r(X1);
            z2 = !klc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        svaVar.l(o40.f(svaVar, r, false, null, 0), false);
        if (TextUtils.isEmpty(starsSubscription.title)) {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                yt5 yt5Var = new yt5(14.0f, i, textView2);
                yt5Var.a(4.0f);
                yt5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(yt5Var, 0, 1, 33);
                yt5Var.b.d0(qt5.p(b8d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(o40.f(svaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        }
        textView.setTextSize(1, y8bVar.r ? 13.0f : 14.0f);
        if (starsSubscription.canceled || starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            textView.setText(fi6.a0(null, null, j2 >= j ? 2131744544 : 2131744550, fi6.u(j2, false)));
            textView3.setVisibility(8);
            xyb.X(textView4, vxb.fk, rxbVar);
            textView4.setText(fi6.M0(starsSubscription.bot_canceled ? z3 ? 2131744535 : 2131744534 : 2131744533, null));
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 < j) {
                textView.setText(fi6.a0(null, null, 2131744550, fi6.u(j3, false)));
                textView3.setVisibility(8);
                zs8.y(textView4, vxb.fk, rxbVar, null, 2131744532);
            } else {
                textView.setText(fi6.a0(null, null, 2131744537, fi6.u(j3, false)));
                textView3.setVisibility(0);
                textView3.setText(g9b.c1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                xyb.X(textView4, vxb.t6, rxbVar);
                int i2 = starsSubscription.pricing.period;
                if (i2 == 2592000) {
                    textView4.setText(fi6.M0(2131744616, null));
                } else if (i2 == 60) {
                    textView4.setText("per minute");
                } else if (i2 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        }
        y8bVar.s = z;
        y8bVar.setWillNotDraw(!z);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new y8b(i, rxbVar, context);
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        Object obj = zhcVar.H;
        if (!(obj instanceof TL_stars.StarsSubscription)) {
            return false;
        }
        Object obj2 = zhcVar2.H;
        if (obj2 instanceof TL_stars.StarsSubscription) {
            return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
        }
        return false;
    }
}
