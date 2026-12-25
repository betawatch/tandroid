// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vsa extends FrameLayout implements w6c, r28 {
    public final yg0 a;
    public final zz0 b;
    public final hh1 c;
    public int d;
    public int e;
    public final /* synthetic */ SessionsActivity f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vsa(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        hh1 hh1Var = new hh1();
        this.c = hh1Var;
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        addView(yg0Var, eff.d(v28.E1, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        byte b = 0;
        hh1Var.j = false;
        hh1Var.n = 1.2f;
        yg0Var.setOnClickListener(new h6(this, (byte) 14));
        int i = d7c.A6;
        d7c.v0(null, i, false);
        int i2 = d7c.X5;
        d7c.v0(null, i2, false);
        int i3 = d7c.xi;
        d7c.v0(null, i3, false);
        d7c.v0(null, i2, false);
        tj6 tj6Var = new tj6(context, null);
        addView(tj6Var, eff.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        tj6Var.setGravity(1);
        f8c.X(tj6Var, i, null);
        tj6Var.setTextSize(1, 15.0f);
        f8c.G(tj6Var, d7c.D6, null);
        f8c.C(tj6Var, d7c.E6, null);
        String M0 = uo6.M0(2131753843, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            tj6Var.setMovementMethod(new ym((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new csc(uo6.M0(2131753847, null), (v5c) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            tj6Var.setMovementMethod(new ym((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new csc(uo6.M0(2131753837, null), (v5c) null), indexOf3, indexOf4 - 1, 33);
        }
        tj6Var.setText(spannableStringBuilder);
        zz0 zz0Var = new zz0((byte) 6, context, this);
        this.b = zz0Var;
        zz0Var.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        zz0Var.setGravity(17);
        zz0Var.setTextSize(1, 14.0f);
        zz0Var.setTypeface(cn.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) uo6.M0(2131748556, null));
        spannableStringBuilder3.setSpan(new nr2(0, getContext().getDrawable(R.drawable.msg_mini_qr)), 0, 1, 0);
        zz0Var.setText(spannableStringBuilder3);
        f8c.X(zz0Var, d7c.Bi, null);
        int M = cn.M(24.0f);
        int v0 = d7c.v0(null, i3, false);
        int v02 = d7c.v0(null, d7c.zi, false);
        zz0Var.setBackground(d7c.h0(M, M, M, M, v0, v02, v02));
        zz0Var.setOnClickListener(new usa(this, b));
        addView(zz0Var, eff.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
        a();
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        SessionsActivity sessionsActivity = this.f;
        i = ((e) sessionsActivity).currentAccount;
        TLRPC.TL_messages_stickerSet r0 = i57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            r0 = i57.e0(i3).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        TLRPC.Document document = (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() <= 6) ? null : tL_messages_stickerSet.documents.get(6);
        jzb d = document != null ? fw3.d(document.thumbs, d7c.W6, 0.2f, false) : null;
        if (d != null) {
            d.d = 512;
            d.e = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            i57.e0(i2).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
        } else {
            tz5 b = tz5.b(document);
            yg0 yg0Var = this.a;
            yg0Var.o(b, "130_130", "tgs", d, tL_messages_stickerSet);
            yg0Var.getImageReceiver().L(2);
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        v28.f(i).b(this, v28.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        v28.f(i).n(this, v28.A0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(276.0f), TLObject.FLAG_30));
    }

    @Override // w6c
    public final void updateColors() {
        try {
            int v0 = d7c.v0(null, d7c.xi, false);
            int v02 = d7c.v0(null, d7c.zi, false);
            zz0 zz0Var = this.b;
            if (zz0Var != null && (v0 != this.d || v02 != this.e)) {
                this.d = v0;
                this.e = v02;
                int M = cn.M(24.0f);
                zz0Var.setBackground(d7c.h0(M, M, M, M, v0, v02, v02));
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
