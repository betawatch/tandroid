// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wma extends LinearLayout implements h0c {
    public final k0c a;
    public final ad0 b;
    public final mf0 c;
    public final xxa d;
    public final TextView e;
    public final ImageView f;
    public final om h;
    public final om n;
    public int r;

    public wma(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        setOrientation(0);
        this.b = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        xxa xxaVar = new xxa(context);
        this.d = xxaVar;
        xxaVar.setTextSize(15);
        xxaVar.setTypeface(bm.o());
        r1c.W(xxaVar, p0c.A6, k0cVar);
        this.h = new om(bm.M(24.0f), 7, xxaVar, false);
        this.n = new om(bm.M(24.0f), 7, xxaVar, false);
        xxaVar.addOnAttachStateChangeListener(new id(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        r1c.X(textView, p0c.Bi, k0cVar);
        int M = bm.M(10.0f);
        int i = p0c.xi;
        ShapeDrawable Z = p0c.Z(M, p0c.u0(i, k0cVar));
        n1c M2 = r1c.M(i);
        textView.setBackground(Z);
        r1c.j(textView, Z, M2, null, k0cVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        r1c.s(imageView, p0c.g6, k0cVar, PorterDuff.Mode.SRC_IN);
        if (!wi6.a0) {
            xxaVar.setGravity(19);
            addView(mf0Var, n6f.t(28, 28, 19, 18, 0, 18, 0));
            addView(xxaVar, n6f.q(0, -1, 1.0f, xw7.D1, 0, 0, 18, 0));
            addView(textView, n6f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, n6f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        xxaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, n6f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, n6f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(xxaVar, n6f.q(0, -1, 1.0f, xw7.D1, 18, 0, 0, 0));
        addView(mf0Var, n6f.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.ii));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void set(int i) {
        Long i2;
        TLRPC.User f = znc.h(i).f();
        ad0 ad0Var = this.b;
        ad0Var.q(f);
        mf0 mf0Var = this.c;
        mf0Var.getImageReceiver().d = i;
        mf0Var.g(f, ad0Var);
        String r = moc.r(f);
        xxa xxaVar = this.d;
        xxaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        om omVar = this.h;
        omVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        om omVar2 = this.n;
        omVar2.y = valueOf2;
        int i3 = p0c.ii;
        k0c k0cVar = this.a;
        omVar.k(Integer.valueOf(p0c.u0(i3, k0cVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                omVar.j(j, false);
                i2 = moc.i(f);
                omVar2.k(Integer.valueOf(p0c.u0(i3, k0cVar)));
                if (i2 == null) {
                    omVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    omVar2.g(null, false);
                } else {
                    omVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (omVar.d()) {
                    omVar = null;
                }
                xxaVar.setLeftDrawable(omVar);
                if (omVar2.d()) {
                    omVar2 = null;
                }
                xxaVar.i(omVar2);
                int i4 = en7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(wi6.E(i4, ','));
            }
        }
        omVar.g(null, false);
        i2 = moc.i(f);
        omVar2.k(Integer.valueOf(p0c.u0(i3, k0cVar)));
        if (i2 == null) {
        }
        if (omVar.d()) {
        }
        xxaVar.setLeftDrawable(omVar);
        if (omVar2.d()) {
        }
        xxaVar.i(omVar2);
        int i42 = en7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(wi6.E(i42, ','));
    }

    @Override // h0c
    public final void updateColors() {
        int i = p0c.A6;
        k0c k0cVar = this.a;
        int u0 = p0c.u0(i, k0cVar);
        xxa xxaVar = this.d;
        xxaVar.setTextColor(u0);
        TextView textView = this.e;
        p0c.A1(p0c.u0(p0c.xi, k0cVar), textView.getBackground());
        textView.invalidate();
        int u02 = p0c.u0(p0c.g6, k0cVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = p0c.ii;
        this.n.k(Integer.valueOf(p0c.u0(i3, k0cVar)));
        try {
            om omVar = this.h;
            if (omVar != null) {
                omVar.k(Integer.valueOf(p0c.u0(i3, k0cVar)));
                xxaVar.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
