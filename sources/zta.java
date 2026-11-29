// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zta extends FrameLayout implements v94, tqb {
    public final wqb a;
    public final FrameLayout b;
    public final iz4 c;
    public final df0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final fn0 r;
    public boolean s;
    public xta w;

    public zta(Context context, wqb wqbVar) {
        super(context);
        this.r = new fn0(0, this, r53.h, 320L, false);
        this.a = wqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        iz4 iz4Var = new iz4(frameLayout, wqbVar, true);
        this.c = iz4Var;
        frameLayout.setBackground(iz4Var);
        iz4Var.x = true;
        addView(frameLayout, dve.e(-1, -1, op7.D1));
        df0 df0Var = new df0(context);
        this.d = df0Var;
        df0Var.getImageReceiver().M(0);
        addView(df0Var, dve.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, dve.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(hm.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(hm.L(5.0f), hm.L(1.0f), hm.L(5.0f), hm.L(1.0f));
        textView2.setBackground(brb.b0(hm.L(10.0f), 285212671));
        addView(textView2, dve.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        a();
    }

    public final void a() {
        int f;
        iz4 iz4Var = this.c;
        iz4Var.A = null;
        Integer num = this.h;
        fn0 fn0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = brb.v(brb.w0(null, brb.d6, false), brb.p1(hm.R1(0.15f, 1.0f, fn0Var.e), this.h.intValue()));
            iz4Var.A = this.h;
            this.b.invalidate();
            textView.setTextColor(co2.f(fn0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = brb.d6;
            int w0 = brb.w0(null, i, false);
            int i2 = brb.G6;
            int f2 = co2.f(fn0Var.e, co2.f(0.05f, w0, brb.w0(null, i2, false)), brb.w0(null, brb.Fi, false));
            textView.setTextColor(co2.f(fn0Var.e, co2.f(0.5f, brb.w0(null, i, false), brb.w0(null, i2, false)), -1));
            f = f2;
        } else {
            f = co2.f(0.5f, co2.p(this.w.a.center_color, op7.d4), co2.p(this.w.a.pattern_color, op7.d4));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (brb.F1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        df0 df0Var = this.d;
        if (document == null) {
            df0Var.b();
            this.n = null;
            return;
        }
        if (this.n == document) {
            return;
        }
        this.n = document;
        TLRPC.PhotoSize w = ad4.w(document.thumbs, hm.L(100.0f), false, null, false);
        gjb f = sq3.f(document, brb.a7, 0.3f, null);
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("_");
        sb.append(i);
        sb.append(z ? "_nolimit_pcache" : "");
        String sb2 = sb.toString();
        df0Var.setLayoutParams(dve.d(i, i, 49, 0.0f, r0 + 17, 0.0f, (80 - i) / 2));
        df0Var.k(ep5.b(document), sb2, ep5.c(w, document), sb2, f, obj);
    }

    @Override // tqb
    public final void updateColors() {
        xta xtaVar;
        try {
            if (this.f == null || this.b == null || this.c == null) {
                return;
            }
            if (this.h == null && !this.s && ((xtaVar = this.w) == null || xtaVar.a == null)) {
                return;
            }
            a();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
