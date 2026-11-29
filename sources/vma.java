// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vma extends FrameLayout implements tqb {
    public final wqb E;
    public int F;
    public final pk7 G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public hg0 a;
    public int b;
    public final df0 c;
    public final yoa d;
    public int e;
    public final TextView f;
    public boolean h;
    public rc0 n;
    public final byte r;
    public final RectF s;
    public gf6 w;
    public oe6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public vma(int i, wqb wqbVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.F = aec.t0;
        this.G = new pk7(this, (byte) 28);
        this.L = "";
        this.E = wqbVar;
        this.r = i;
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(21.0f));
        this.n = new rc0((wqb) null);
        yoa yoaVar = new yoa(context);
        this.d = yoaVar;
        op7.i(yoaVar);
        yoaVar.setTextSize(16);
        asb.W(yoaVar, brb.G6, wqbVar);
        yoaVar.setTypeface(hm.o());
        yoaVar.setGravity(nd6.a0 ? 5 : 3);
        yoaVar.setScrollNonFitText(true);
        boolean z2 = nd6.a0;
        if (z) {
            addView(df0Var, dve.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = nd6.a0;
            addView(yoaVar, dve.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            asb.X(textView, brb.A6, wqbVar);
            textView.setGravity(nd6.a0 ? 5 : 3);
            boolean z4 = nd6.a0;
            addView(textView, dve.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(df0Var, dve.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = nd6.a0;
            addView(yoaVar, dve.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        vma vmaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) > 1.0E-6d || Math.abs(this.J - d2) > 1.0E-6d || TextUtils.isEmpty(this.L)) {
            this.H = true;
            vmaVar = this;
            Utilities.e.c(new uma(vmaVar, d, d2, (byte) 0));
        } else {
            vmaVar = this;
        }
        return vmaVar.L;
    }

    public final void b(s67 s67Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        yoa yoaVar = this.d;
        df0 df0Var = this.c;
        wqb wqbVar = this.E;
        TextView textView = this.f;
        if (s67Var != null && (message = s67Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            asb.x(this, drawable, brb.ej, wqbVar, PorterDuff.Mode.MULTIPLY);
            int v0 = brb.v0(brb.kj, wqbVar);
            hg0 h0 = brb.h0(hm.L(42.0f), v0, v0);
            this.a = h0;
            this.b = v0;
            go2 go2Var = new go2(h0, drawable);
            int L = hm.L(42.0f);
            int L2 = hm.L(42.0f);
            go2Var.h = L;
            go2Var.n = L2;
            int L3 = hm.L(24.0f);
            int L4 = hm.L(24.0f);
            go2Var.e = L3;
            go2Var.f = L4;
            df0Var.setImageDrawable(go2Var);
            yoaVar.l(b10.f(yoaVar, ye7.t1(this.F).B1(fh3.n(s67Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = s67Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), hm.q.x - hm.L(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long Z0 = s67Var.Z0();
        if (s67.l3(s67Var.k)) {
            Z0 = s67.B1(s67Var.k.fwd_from.from_id);
        }
        this.F = s67Var.K1;
        String str2 = !TextUtils.isEmpty(s67Var.k.media.address) ? s67Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(s67Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.F;
            if (Z0 > 0) {
                TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(Z0));
                if (Y1 != null) {
                    this.n = new rc0(0, Y1);
                    charSequence = nec.r(Y1);
                    df0Var.g(Y1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = s67Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-Z0));
                if (N0 != null) {
                    rc0 rc0Var = new rc0(N0);
                    this.n = rc0Var;
                    charSequence = N0.title;
                    df0Var.g(N0, rc0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = s67Var.k.media.geo;
                    charSequence = a(geoPoint2.lat, geoPoint2._long);
                    isEmpty = false;
                }
            }
        } else {
            f = 42.0f;
            charSequence = "";
        }
        if (TextUtils.isEmpty(charSequence)) {
            if (this.K == null) {
                SpannableString spannableString = new SpannableString("dkaraush has been here");
                this.K = spannableString;
                spannableString.setSpan(new xc6(yoaVar, hm.L(100.0f), 0, wqbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(s67Var.k.media.title)) {
                charSequence = s67Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            asb.x(this, drawable2, brb.ej, wqbVar, PorterDuff.Mode.MULTIPLY);
            int v02 = brb.v0(brb.kj, wqbVar);
            hg0 h02 = brb.h0(hm.L(f), v02, v02);
            this.a = h02;
            this.b = v02;
            go2 go2Var2 = new go2(h02, drawable2);
            int L5 = hm.L(f);
            int L6 = hm.L(f);
            go2Var2.h = L5;
            go2Var2.n = L6;
            int L7 = hm.L(24.0f);
            int L8 = hm.L(24.0f);
            go2Var2.e = L7;
            go2Var2.f = L8;
            df0Var.setImageDrawable(go2Var2);
        }
        yoaVar.l(charSequence, false);
        double d = s67Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(s67Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(nd6.M0(2131748501, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(nd6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + nd6.y(distanceTo, 0, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hm.c3(this.G);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hm.r(this.G);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        gf6 gf6Var = this.w;
        if (gf6Var == null) {
            oe6 oe6Var = this.x;
            if (oe6Var == null) {
                return;
            }
            TLRPC.Message message = oe6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = gf6Var.c;
            i2 = gf6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.F).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = nd6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(hm.L(13.0f), hm.L(textView != null ? 18.0f : 12.0f), hm.L(43.0f), hm.L(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - hm.L(43.0f), hm.L(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - hm.L(13.0f), hm.L(textView == null ? 42.0f : 48.0f));
            }
            wqb wqbVar = this.E;
            int v0 = textView == null ? brb.v0(brb.pj, wqbVar) : brb.v0(brb.jj, wqbVar);
            brb.l2.setColor(v0);
            brb.F2.setColor(v0);
            int alpha = brb.l2.getAlpha();
            brb.l2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, brb.l2);
            brb.l2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, brb.l2);
            brb.l2.setAlpha(alpha);
            if (!z) {
                String C = nd6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (brb.F2.measureText(C) / 2.0f), hm.L(textView != null ? 37.0f : 31.0f), brb.F2);
                return;
            }
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (brb.F2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = brb.F2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(bq1.A(2, (int) rectF.centerX(), this.M), bq1.y(2, (int) rectF.centerY(), this.M), bq1.w(2, (int) rectF.centerX(), this.M), bq1.i(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hm.L(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-hm.L(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(gf6 gf6Var) {
        this.w = gf6Var;
        this.F = gf6Var.e;
        df0 df0Var = this.c;
        df0Var.getImageReceiver().d = this.F;
        boolean D = fh3.D(gf6Var.a);
        int i = this.F;
        yoa yoaVar = this.d;
        if (D) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(gf6Var.a));
            if (Y1 != null) {
                this.n.q(Y1);
                yoaVar.l(rw2.m(0, Y1.first_name, Y1.last_name), false);
                df0Var.g(Y1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-gf6Var.a));
        if (N0 != null) {
            this.n.p(N0);
            yoaVar.l(N0.title, false);
            df0Var.g(N0, this.n);
        }
    }

    @Override // tqb
    public final void updateColors() {
        int v0;
        try {
            if (this.a == null || (v0 = brb.v0(brb.kj, this.E)) == this.b) {
                return;
            }
            this.b = v0;
            brb.F1(this.a, v0, false);
            brb.F1(this.a, v0, true);
            this.a.invalidateSelf();
            df0 df0Var = this.c;
            if (df0Var != null) {
                df0Var.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
