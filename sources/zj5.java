// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class zj5 extends FrameLayout implements ptb {
    public final tm E;
    public boolean F;
    public final tm G;
    public long H;
    public int I;
    public gq8 J;
    public Drawable K;
    public final af0 a;
    public final xb b;
    public final oc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final b03 s;
    public final di2 w;
    public final boolean x;
    public boolean y;

    public zj5(stb stbVar, Context context, boolean z) {
        super(context);
        this.c = new oc0((stb) null);
        this.h = ygc.t0;
        j63 j63Var = j63.h;
        this.E = new tm(this, 0L, 350L, j63Var);
        this.G = new tm(this, 0L, 350L, j63Var);
        this.I = xtb.d6;
        this.x = z;
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(27.0f));
        addView(af0Var, tye.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        xb xbVar = new xb(context, (byte) 21);
        this.b = xbVar;
        es7.i(xbVar);
        vub.X(xbVar, xtb.G6, stbVar);
        xbVar.setTextSize(1, 12.0f);
        xbVar.setMaxLines(1);
        xbVar.setGravity(49);
        xbVar.setLines(1);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(xbVar, tye.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        b03 b03Var = new b03(context, stbVar);
        this.s = b03Var;
        addView(b03Var, tye.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = xtb.W8;
        int i2 = xtb.U8;
        a03 a03Var = b03Var.a;
        a03Var.v = i;
        a03Var.w = i2;
        b03Var.setGravity(5);
        if (z) {
            di2 di2Var = new di2(21, stbVar, context);
            this.w = di2Var;
            di2Var.b(xtb.B5, xtb.h5, xtb.C5);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(4);
            di2Var.setProgressDelegate(new o35((Object) this, (byte) 10));
            addView(di2Var, tye.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            di2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = uh3.D(j);
        af0 af0Var = this.a;
        int i = this.h;
        oc0 oc0Var = this.c;
        xb xbVar = this.b;
        if (D) {
            TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (X1 != null) {
                xbVar.setText(mhc.k(X1, true));
            } else {
                xbVar.setText("");
            }
            oc0Var.q(this.e);
            af0Var.g(this.e, oc0Var);
        } else {
            TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (M0 != null) {
                xbVar.setText(M0.title);
            } else {
                xbVar.setText("");
            }
            oc0Var.p(M0);
            this.e = null;
            af0Var.g(M0, oc0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = zg7.s5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = zg7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) zg7.s1(i5).R.f(this.f);
        b03 b03Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            b03Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            b03Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact O2 = (!this.y || this.e == null) ? null : zg7.s1(this.h).O2(this.e.id);
        boolean z2 = O2 instanceof TL_account.requirementToContactPremium;
        if (this.F == z2 && this.H == uh3.j(O2)) {
            return;
        }
        this.F = z2;
        this.H = uh3.j(O2);
        if (!z) {
            this.E.f(this.F, true);
            this.G.f(this.H > 0, true);
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006b  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        float d;
        gq8 gq8Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.F && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || zg7.s1(i).a0.containsKey(Long.valueOf(this.e.id))) {
                    z = true;
                    if (!this.r) {
                        this.n = z ? 1.0f : 0.0f;
                    }
                    float f = this.n;
                    if (z) {
                        if (f != 0.0f) {
                            float f2 = f - 0.10666667f;
                            this.n = f2;
                            if (f2 < 0.0f) {
                                this.n = 0.0f;
                            }
                            invalidate();
                        }
                    } else if (f != 1.0f) {
                        float f3 = f + 0.10666667f;
                        this.n = f3;
                        if (f3 > 1.0f) {
                            this.n = 1.0f;
                        }
                        invalidate();
                    }
                    d = this.E.d(this.F);
                    if (d <= 0.0f) {
                        float height = (view.getHeight() / 2.0f) + view.getY() + ol.M(18.0f);
                        float width = (view.getWidth() / 2.0f) + view.getX() + ol.M(18.0f);
                        canvas.save();
                        xtb.s0.setColor(xtb.w0(null, this.I, false));
                        canvas.drawCircle(width, height, ol.M(11.33f) * d, xtb.s0);
                        gq8 gq8Var2 = this.J;
                        if (gq8Var2 == null) {
                            gq8 gq8Var3 = new gq8(xtb.Ck, xtb.Dk, -1, -1, null);
                            this.J = gq8Var3;
                            gq8Var = gq8Var3;
                        } else {
                            gq8Var = gq8Var2;
                        }
                        gq8Var.d((int) (width - ol.M(10.0f)), 0.0f, (int) (height - ol.M(10.0f)), (int) (ol.M(10.0f) + width), 0.0f, (int) (ol.M(10.0f) + height));
                        canvas.drawCircle(width, height, ol.M(10.0f) * d, this.J.f);
                        if (this.K == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                            this.K = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        }
                        this.K.setBounds((int) (width - (((r6.getIntrinsicWidth() / 2.0f) * 0.875f) * d)), (int) (height - (((this.K.getIntrinsicHeight() / 2.0f) * 0.875f) * d)), (int) (((this.K.getIntrinsicWidth() / 2.0f) * 0.875f * d) + width), (int) (((this.K.getIntrinsicHeight() / 2.0f) * 0.875f * d) + height));
                        this.K.setAlpha((int) (d * 255.0f));
                        this.K.draw(canvas);
                        canvas.restore();
                    } else if (this.n != 0.0f) {
                        int M = ol.M(53.0f);
                        int M2 = ol.M(59.0f);
                        canvas.save();
                        float f4 = this.n;
                        float f5 = M2;
                        float f6 = M;
                        canvas.scale(f4, f4, f5, f6);
                        xtb.s0.setColor(xtb.w0(null, this.I, false));
                        canvas.drawCircle(f5, f6, ol.M(7.0f), xtb.s0);
                        xtb.s0.setColor(xtb.w0(null, xtb.T8, false));
                        canvas.drawCircle(f5, f6, ol.M(5.0f), xtb.s0);
                        canvas.restore();
                    }
                    this.r = true;
                }
            }
            z = false;
            if (!this.r) {
            }
            float f7 = this.n;
            if (z) {
            }
            d = this.E.d(this.F);
            if (d <= 0.0f) {
            }
            this.r = true;
        }
        return drawChild;
    }

    public long getDialogId() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            af0 af0Var = this.a;
            int measuredWidth = (af0Var.getMeasuredWidth() / 2) + af0Var.getLeft();
            int measuredHeight = (af0Var.getMeasuredHeight() / 2) + af0Var.getTop();
            xtb.n0.setColor(xtb.w0(null, xtb.B5, false));
            xtb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, ol.M(28.0f), xtb.n0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(86.0f), TLObject.FLAG_30));
        this.s.a.D = ol.M(13.0f);
    }

    @Override // ptb
    public final void updateColors() {
        try {
            b03 b03Var = this.s;
            if (b03Var != null) {
                b03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
