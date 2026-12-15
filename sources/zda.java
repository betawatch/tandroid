// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zda extends FrameLayout implements vxb {
    public final gd7 E;
    public final gn F;
    public final gn G;
    public final gn H;
    public final io I;
    public final wv9 a;
    public final int b;
    public int c;
    public final int d;
    public final vva e;
    public final vva f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final yxb x;
    public boolean y;

    /* JADX WARN: Removed duplicated region for block: B:45:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zda(yxb yxbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = dlc.t0;
        gd7 gd7Var = new gd7(this, (byte) 27);
        this.E = gd7Var;
        f73 f73Var = f73.h;
        this.F = new gn(350L, this, f73Var);
        this.G = new gn(350L, this, f73Var);
        this.H = new gn(350L, this, f73Var);
        io ioVar = new io(false, true, false);
        this.I = ioVar;
        ioVar.n(0.3f, 320L, f73Var);
        ioVar.w(bm.M(12.0f));
        ioVar.x(Typeface.DEFAULT_BOLD);
        ioVar.b = 17;
        ioVar.setCallback(this);
        this.x = yxbVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = hi6.a0;
        addView(imageView, h3f.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        vva vvaVar = new vva(context);
        this.f = vvaVar;
        vvaVar.setTextSize(16);
        vvaVar.setGravity(hi6.a0 ? 5 : 3);
        vvaVar.setTypeface(bm.o());
        boolean z4 = hi6.a0;
        addView(vvaVar, h3f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        vva vvaVar2 = new vva(context);
        this.e = vvaVar2;
        vvaVar2.setTextSize(14);
        ezb.W(vvaVar2, cyb.u6, yxbVar);
        vvaVar2.setGravity(hi6.a0 ? 5 : 3);
        boolean z5 = hi6.a0;
        addView(vvaVar2, h3f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        vvaVar.setTag(Integer.valueOf(z ? z2 ? cyb.k7 : cyb.aj : cyb.Xi));
        ezb.W(vvaVar, z ? z2 ? cyb.k7 : cyb.aj : cyb.Xi, yxbVar);
        if (!z) {
            i = cyb.Vi;
            i2 = cyb.Wi;
        } else {
            if (z2) {
                i3 = cyb.fk;
                imageView.setTag(Integer.valueOf(i3));
                wv9 f0 = cyb.f0(bm.M(46.0f), cyb.u0(!z ? z2 ? cyb.fk : cyb.Yi : cyb.Vi, yxbVar), cyb.u0(!z ? z2 ? cyb.fk : cyb.Yi : cyb.Vi, yxbVar));
                this.a = f0;
                this.c = 0;
                this.b = !z ? z2 ? cyb.fk : cyb.Yi : cyb.Vi;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    ezb.x(this, mutate, cyb.Wi, yxbVar, PorterDuff.Mode.MULTIPLY);
                    lp2 lp2Var = new lp2(f0, mutate);
                    int M = bm.M(46.0f);
                    int M2 = bm.M(46.0f);
                    lp2Var.h = M;
                    lp2Var.n = M2;
                    int M3 = bm.M(24.0f);
                    int M4 = bm.M(24.0f);
                    lp2Var.e = M3;
                    lp2Var.f = M4;
                    imageView.setBackgroundDrawable(lp2Var);
                } else {
                    this.r = new RectF();
                    xna xnaVar = new xna(getContext(), z2 ? 5 : 4);
                    ezb.x(this, xnaVar, cyb.Zi, yxbVar, PorterDuff.Mode.MULTIPLY);
                    lp2 lp2Var2 = new lp2(f0, xnaVar);
                    int M5 = bm.M(46.0f);
                    int M6 = bm.M(46.0f);
                    lp2Var2.h = M5;
                    lp2Var2.n = M6;
                    imageView.setBackgroundDrawable(lp2Var2);
                    if (!z2) {
                        bm.r(gd7Var);
                        bm.g3(gd7Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = cyb.Yi;
            i2 = cyb.Zi;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        wv9 f02 = cyb.f0(bm.M(46.0f), cyb.u0(!z ? z2 ? cyb.fk : cyb.Yi : cyb.Vi, yxbVar), cyb.u0(!z ? z2 ? cyb.fk : cyb.Yi : cyb.Vi, yxbVar));
        this.a = f02;
        this.c = 0;
        this.b = !z ? z2 ? cyb.fk : cyb.Yi : cyb.Vi;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        ak6 h = bk6.f(this.d).h(this.n);
        if (h == null) {
            b(hi6.M0(2131745252, null), hi6.M0(2131745247, null));
            return;
        }
        if (!this.w) {
            b(hi6.M0(2131745028, null), hi6.M0(2131745027, null));
            return;
        }
        String M0 = hi6.M0(2131744398, null);
        int i = h.h.k.edit_date;
        b(M0, hi6.D(i != 0 ? i : r0.date));
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        int i = this.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public final void b(String str, String str2) {
        this.f.l(str, false);
        this.e.l(str2, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r != null) {
            gd7 gd7Var = this.E;
            bm.r(gd7Var);
            bm.g3(gd7Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.E);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        int i;
        Paint T0;
        boolean z = this.y;
        yxb yxbVar = this.x;
        if (!z || (T0 = cyb.T0(yxbVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(hi6.a0 ? 0.0f : bm.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (hi6.a0 ? bm.M(73.0f) : 0), getMeasuredHeight(), T0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        ak6 h = bk6.f(i2).h(this.n);
        gn gnVar = this.F;
        float f = gnVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        gn gnVar2 = this.G;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            gnVar2.getClass();
            e = gnVar2.e(false, 0.0f);
        } else {
            f = Math.abs(i - currentTime) / h.d;
            e = gnVar2.d(true);
        }
        float f2 = e;
        float f3 = f;
        if (f2 <= 0.0f) {
            return;
        }
        boolean z2 = hi6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(bm.M(13.0f), (getMeasuredHeight() / 2.0f) - bm.M(15.0f), bm.M(43.0f), (getMeasuredHeight() / 2.0f) + bm.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - bm.M(43.0f), (getMeasuredHeight() / 2.0f) - bm.M(15.0f), getMeasuredWidth() - bm.M(13.0f), (getMeasuredHeight() / 2.0f) + bm.M(15.0f));
        }
        canvas2.save();
        float U1 = bm.U1(0.6f, 1.0f, f2);
        canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
        int u0 = cyb.u0(cyb.bj, yxbVar);
        cyb.f2.setColor(u0);
        int alpha = cyb.f2.getAlpha();
        float f4 = alpha;
        cyb.f2.setAlpha((int) (0.2f * f4 * f2));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, cyb.f2);
        cyb.f2.setAlpha((int) (f4 * f2));
        canvas.drawArc(this.r, -90.0f, gnVar.e(false, f3) * (-360.0f), false, cyb.f2);
        cyb.f2.setAlpha(alpha);
        io ioVar = this.I;
        if (h != null) {
            ioVar.t(hi6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = ioVar.i.length();
        float e2 = this.H.e(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
        ioVar.u(u0);
        ioVar.C = (int) (f2 * 255.0f);
        ioVar.setBounds((int) rectF.left, (int) (rectF.centerY() - bm.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + bm.M(12.0f)));
        ioVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (bk6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // vxb
    public final void updateColors() {
        int u0;
        wv9 wv9Var = this.a;
        if (wv9Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (u0 = cyb.u0(i, this.x)) == this.c) {
                    return;
                }
                this.c = u0;
                cyb.F1(wv9Var, u0, false);
                cyb.F1(wv9Var, u0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }
}
