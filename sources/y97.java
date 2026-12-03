// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Date;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class y97 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final stb c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final long n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final Runnable y;

    /* JADX WARN: Multi-variable type inference failed */
    public y97(Context context, int i, u87 u87Var, Runnable runnable, stb stbVar) {
        super(context);
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i2 = u87Var.K1;
        this.a = i2;
        this.c = stbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = u87Var.k;
        this.E = currentTime - message.date;
        this.n = u87.B0(message);
        this.r = u87Var.f1();
        TLRPC.Message message2 = u87Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (messageFwdHeader = message2.fwd_from) == null) ? 0 : messageFwdHeader.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, sye.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? ah7.s1(i2).n4.g0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : u87.R4(u87Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        uub.x(this, mutate, wtb.F8, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new ze6(textView, pl.M(96.0f), pl.M(2.0f), stbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = wtb.j5;
        uub.Y(textView, uub.K(0.7f, i3), stbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, sye.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, sye.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        uub.X(textView2, i3, stbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = op8.m(linearLayout, textView2, sye.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = pl.M(20.0f);
        int i4 = wtb.d7;
        ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.75f, wtb.v0(i4, stbVar)));
        qub K = uub.K(0.75f, i4);
        m.setBackground(b0);
        uub.j(m, b0, K, null, stbVar);
        uub.X(m, i3, stbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(pl.M(5.33f), pl.M(2.0f), pl.M(5.33f), pl.M(2.33f));
        linearLayout.addView(m, sye.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, stb stbVar) {
        byte b = 1;
        p71 p71Var = new p71(b, stbVar, context, false);
        p71Var.H(wtb.v0(wtb.h5, stbVar));
        boolean N3 = ah7.s1(i).N3();
        LinearLayout i2 = ep9.i(context, 1);
        i2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        o79 o79Var = new o79(context);
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        o79Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        o79Var.d();
        o79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pl.M(80.0f);
        int i3 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i3, stbVar));
        qub M2 = uub.M(i3);
        o79Var.setBackground(K);
        uub.j(o79Var, K, M2, null, stbVar);
        i2.addView(o79Var, sye.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        int i4 = wtb.j5;
        uub.X(textView, i4, stbVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(qf6.M0(z ? 2131746761 : 2131746671, null));
        i2.addView(textView, sye.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        uub.X(textView2, i4, stbVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? mhc.k(ah7.s1(i).X1(Long.valueOf(j)), true) : "";
        ep9.q(null, null, z ? N3 ? 2131746757 : 2131746758 : N3 ? 2131746667 : 2131746668, new Object[]{k}, textView2);
        i2.addView(textView2, sye.t(-1, -2, 1, 32, 9, 32, 19));
        b61 i5 = zzb.i(24, stbVar, context, true);
        i5.i(qf6.M0(z ? 2131746763 : 2131746673, null), false, true);
        i2.addView(i5, sye.r(-1, 48, 1));
        i5.setOnClickListener(new yo3(i5, z, i, p71Var, runnable2, context, stbVar));
        if (!N3) {
            x97 x97Var = new x97(context, stbVar);
            x97Var.setGravity(17);
            x97Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            uub.W(x97Var, wtb.z6, stbVar);
            x97Var.l(" " + qf6.M0(2131746745, null) + " ", false);
            x97Var.setTextSize(14);
            i2.addView(x97Var, sye.t(es7.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(pl.o());
            textView3.setGravity(17);
            uub.X(textView3, i4, stbVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(qf6.M0(z ? 2131746760 : 2131746670, null));
            i2.addView(textView3, sye.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            uub.X(textView4, i4, stbVar);
            textView4.setTextSize(1, 14.0f);
            ep9.q(null, null, z ? 2131746756 : 2131746666, new Object[]{k}, textView4);
            i2.addView(textView4, sye.t(-1, -2, 1, 32, 9, 32, 19));
            up8 up8Var = new up8(stbVar, context, true);
            up8Var.setOnClickListener(new fy2(z, p71Var, runnable, b));
            up8Var.c(qf6.M0(z ? 2131746762 : 2131746672, null), false, false);
            i2.addView(up8Var, sye.t(-1, 48, 1, 0, 0, 0, 4));
        }
        p71Var.N = i2;
        p71Var.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z == 1) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (ah7.s1(this.a).n4.g0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? qf6.a0(null, null, 2131746904, qf6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? qf6.a0(null, null, 2131746903, qf6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? qf6.a0(null, null, 2131746905, qf6.D0().p0().format(new Date(j)), qf6.D0().o0().format(new Date(j))) : qf6.a0(null, null, 2131746905, qf6.D0().B0().format(new Date(j)), qf6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            } else {
                str = qf6.L(this.w);
            }
            textView.setText(str);
            return;
        }
        if (z != 2) {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = ah7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new h55(this, (byte) 10));
            return;
        }
        this.d.setAlpha(1.0f);
        this.h.setAlpha(0.0f);
        this.f.setVisibility(8);
        TextView textView2 = this.e;
        long j2 = this.x * 1000;
        try {
            Calendar calendar2 = Calendar.getInstance();
            int i5 = calendar2.get(6);
            int i6 = calendar2.get(1);
            calendar2.setTimeInMillis(j2);
            int i7 = calendar2.get(6);
            int i8 = calendar2.get(1);
            str = (i7 == i5 && i6 == i8) ? qf6.a0(null, null, 2131746913, qf6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? qf6.a0(null, null, 2131746912, qf6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? qf6.a0(null, null, 2131746914, qf6.D0().p0().format(new Date(j2)), qf6.D0().o0().format(new Date(j2))) : qf6.a0(null, null, 2131746914, qf6.D0().B0().format(new Date(j2)), qf6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        y21 y21Var;
        super.onDetachedFromWindow();
        u31 u31Var = u31.x;
        if (u31Var == null || (y21Var = u31Var.e) == null || y21Var.getParent() == null || !(u31Var.e.getParent().getParent() instanceof m21)) {
            return;
        }
        u31Var.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        View view = (View) getParent();
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (this.G < 0.0f) {
            this.G = 0.0f;
            boolean z = this.b;
            TextView textView = this.e;
            if (z) {
                this.G = textView.getPaint().measureText(textView.getText().toString()) + pl.M(48.0f);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.G, pl.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(qf6.M0(2131746907, null)) + pl.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(qf6.M0(2131746911, null) + this.f.getPaint().measureText(qf6.M0(2131746909, null))) + pl.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(qf6.a0(null, null, 2131746908, qf6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) pl.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(qf6.a0(null, null, 2131746906, qf6.D0().o0().format(new Date(currentTimeMillis)))) + pl.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(qf6.a0(null, null, 2131746910, qf6.D0().p0().format(new Date(currentTimeMillis)), qf6.D0().o0().format(new Date(currentTimeMillis)))) + pl.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(qf6.a0(null, null, 2131746910, qf6.D0().B0().format(new Date(currentTimeMillis)), qf6.D0().o0().format(new Date(currentTimeMillis)))) + pl.M(f));
                }
            }
        }
        int i4 = TLObject.FLAG_30;
        if (view != null && view.getWidth() > 0) {
            size = view.getWidth();
            mode = 1073741824;
        }
        float f2 = size;
        float f3 = this.G;
        if (f2 < f3 || mode == Integer.MIN_VALUE) {
            size = (int) f3;
        } else {
            i4 = mode;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, i4), i2);
    }
}
