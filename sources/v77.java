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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v77 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final wqb c;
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
    public v77(Context context, int i, s67 s67Var, Runnable runnable, wqb wqbVar) {
        super(context);
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i2 = s67Var.K1;
        this.a = i2;
        this.c = wqbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = s67Var.k;
        this.E = currentTime - message.date;
        this.n = s67.B0(message);
        this.r = s67Var.e1();
        TLRPC.Message message2 = s67Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (messageFwdHeader = message2.fwd_from) == null) ? 0 : messageFwdHeader.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, dve.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? ye7.t1(i2).m4.f0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : s67.Q4(s67Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        asb.x(this, mutate, brb.F8, wqbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new xc6(textView, hm.L(96.0f), hm.L(2.0f), wqbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = brb.j5;
        asb.Y(textView, asb.K(0.7f, i3), wqbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, dve.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, dve.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        asb.X(textView2, i3, wqbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = um8.m(linearLayout, textView2, dve.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int L = hm.L(20.0f);
        int i4 = brb.d7;
        ShapeDrawable b0 = brb.b0(L, brb.p1(0.75f, brb.v0(i4, wqbVar)));
        wrb K = asb.K(0.75f, i4);
        m.setBackground(b0);
        asb.j(m, b0, K, null, wqbVar);
        asb.X(m, i3, wqbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(hm.L(5.33f), hm.L(2.0f), hm.L(5.33f), hm.L(2.33f));
        linearLayout.addView(m, dve.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, wqb wqbVar) {
        q71 q71Var = new q71(1, wqbVar, context, false);
        q71Var.K(brb.v0(brb.h5, wqbVar));
        boolean N3 = ye7.t1(i).N3();
        LinearLayout j2 = mk9.j(context, 1);
        j2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        t49 t49Var = new t49(context);
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        t49Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        t49Var.d();
        t49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int L = hm.L(80.0f);
        int i2 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i2, wqbVar));
        wrb M = asb.M(i2);
        t49Var.setBackground(K);
        asb.j(t49Var, K, M, null, wqbVar);
        j2.addView(t49Var, dve.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        int i3 = brb.j5;
        asb.X(textView, i3, wqbVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(nd6.M0(z ? 2131746742 : 2131746652, null));
        j2.addView(textView, dve.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        asb.X(textView2, i3, wqbVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? nec.k(ye7.t1(i).Y1(Long.valueOf(j)), true) : "";
        mk9.r(null, null, z ? N3 ? 2131746738 : 2131746739 : N3 ? 2131746648 : 2131746649, new Object[]{k}, textView2);
        j2.addView(textView2, dve.t(-1, -2, 1, 32, 9, 32, 19));
        c61 i4 = yqb.i(24, wqbVar, context, true);
        i4.i(nd6.M0(z ? 2131746744 : 2131746654, null), false, true);
        j2.addView(i4, dve.r(-1, 48, 1));
        i4.setOnClickListener(new eo3(i4, z, i, q71Var, runnable2, context, wqbVar));
        if (!N3) {
            u77 u77Var = new u77(context, wqbVar);
            u77Var.setGravity(17);
            u77Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            asb.W(u77Var, brb.z6, wqbVar);
            u77Var.l(" " + nd6.M0(2131746726, null) + " ", false);
            u77Var.setTextSize(14);
            j2.addView(u77Var, dve.t(op7.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(hm.o());
            textView3.setGravity(17);
            asb.X(textView3, i3, wqbVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(nd6.M0(z ? 2131746741 : 2131746651, null));
            j2.addView(textView3, dve.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            asb.X(textView4, i3, wqbVar);
            textView4.setTextSize(1, 14.0f);
            mk9.r(null, null, z ? 2131746737 : 2131746647, new Object[]{k}, textView4);
            j2.addView(textView4, dve.t(-1, -2, 1, 32, 9, 32, 19));
            an8 an8Var = new an8(wqbVar, context, true);
            an8Var.setOnClickListener(new nx2(z, q71Var, runnable));
            an8Var.c(nd6.M0(z ? 2131746743 : 2131746653, null), false, false);
            j2.addView(an8Var, dve.t(-1, 48, 1, 0, 0, 0, 4));
        }
        q71Var.O = j2;
        q71Var.show();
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
            if (ye7.t1(this.a).m4.f0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? nd6.a0(null, null, 2131746885, nd6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? nd6.a0(null, null, 2131746884, nd6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? nd6.a0(null, null, 2131746886, nd6.D0().p0().format(new Date(j)), nd6.D0().o0().format(new Date(j))) : nd6.a0(null, null, 2131746886, nd6.D0().B0().format(new Date(j)), nd6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            } else {
                str = nd6.L(this.w);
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
            tL_messages_getOutboxReadDate.peer = ye7.t1(this.a).k1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new o35(this, (byte) 10));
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
            str = (i7 == i5 && i6 == i8) ? nd6.a0(null, null, 2131746894, nd6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? nd6.a0(null, null, 2131746893, nd6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? nd6.a0(null, null, 2131746895, nd6.D0().p0().format(new Date(j2)), nd6.D0().o0().format(new Date(j2))) : nd6.a0(null, null, 2131746895, nd6.D0().B0().format(new Date(j2)), nd6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        z21 z21Var;
        super.onDetachedFromWindow();
        v31 v31Var = v31.x;
        if (v31Var == null || (z21Var = v31Var.e) == null || z21Var.getParent() == null || !(v31Var.e.getParent().getParent() instanceof n21)) {
            return;
        }
        v31Var.b();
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
                this.G = textView.getPaint().measureText(textView.getText().toString()) + hm.L(48.0f);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.G, hm.L(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(nd6.M0(2131746888, null)) + hm.L(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(nd6.M0(2131746892, null) + this.f.getPaint().measureText(nd6.M0(2131746890, null))) + hm.L(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(nd6.a0(null, null, 2131746889, nd6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) hm.L(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(nd6.a0(null, null, 2131746887, nd6.D0().o0().format(new Date(currentTimeMillis)))) + hm.L(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(nd6.a0(null, null, 2131746891, nd6.D0().p0().format(new Date(currentTimeMillis)), nd6.D0().o0().format(new Date(currentTimeMillis)))) + hm.L(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(nd6.a0(null, null, 2131746891, nd6.D0().B0().format(new Date(currentTimeMillis)), nd6.D0().o0().format(new Date(currentTimeMillis)))) + hm.L(f));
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
