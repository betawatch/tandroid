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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yh5 extends FrameLayout implements tqb {
    public final mn E;
    public boolean F;
    public final mn G;
    public long H;
    public int I;
    public mn8 J;
    public Drawable K;
    public final df0 a;
    public final xb b;
    public final rc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final kz2 s;
    public final vh2 w;
    public final boolean x;
    public boolean y;

    public yh5(wqb wqbVar, Context context, boolean z) {
        super(context);
        this.c = new rc0((wqb) null);
        this.h = aec.t0;
        r53 r53Var = r53.h;
        this.E = new mn(this, 0L, 350L, r53Var);
        this.G = new mn(this, 0L, 350L, r53Var);
        this.I = brb.d6;
        this.x = z;
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(27.0f));
        addView(df0Var, dve.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        xb xbVar = new xb(context, (byte) 21);
        this.b = xbVar;
        op7.i(xbVar);
        asb.X(xbVar, brb.G6, wqbVar);
        xbVar.setTextSize(1, 12.0f);
        xbVar.setMaxLines(1);
        xbVar.setGravity(49);
        xbVar.setLines(1);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(xbVar, dve.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        kz2 kz2Var = new kz2(context, wqbVar);
        this.s = kz2Var;
        addView(kz2Var, dve.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = brb.W8;
        int i2 = brb.U8;
        jz2 jz2Var = kz2Var.a;
        jz2Var.v = i;
        jz2Var.w = i2;
        kz2Var.setGravity(5);
        if (z) {
            vh2 vh2Var = new vh2(21, wqbVar, context);
            this.w = vh2Var;
            vh2Var.b(brb.B5, brb.h5, brb.C5);
            vh2Var.setDrawUnchecked(false);
            vh2Var.setDrawBackgroundAsArc(4);
            vh2Var.setProgressDelegate(new ux4((Object) this, (byte) 13));
            addView(vh2Var, dve.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            vh2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = fh3.D(j);
        df0 df0Var = this.a;
        int i = this.h;
        rc0 rc0Var = this.c;
        xb xbVar = this.b;
        if (D) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            this.e = Y1;
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (Y1 != null) {
                xbVar.setText(nec.k(Y1, true));
            } else {
                xbVar.setText("");
            }
            rc0Var.q(this.e);
            df0Var.g(this.e, rc0Var);
        } else {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (N0 != null) {
                xbVar.setText(N0.title);
            } else {
                xbVar.setText("");
            }
            rc0Var.p(N0);
            this.e = null;
            df0Var.g(N0, rc0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = ye7.t5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = ye7.t1(i5).Y1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) ye7.t1(i5).R.f(this.f);
        kz2 kz2Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            kz2Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            kz2Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact Q2 = (!this.y || this.e == null) ? null : ye7.t1(this.h).Q2(this.e.id);
        boolean z2 = Q2 instanceof TL_account.requirementToContactPremium;
        if (this.F == z2 && this.H == fh3.j(Q2)) {
            return;
        }
        this.F = z2;
        this.H = fh3.j(Q2);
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
        mn8 mn8Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.F && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || ye7.t1(i).a0.containsKey(Long.valueOf(this.e.id))) {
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
                        float height = (view.getHeight() / 2.0f) + view.getY() + hm.L(18.0f);
                        float width = (view.getWidth() / 2.0f) + view.getX() + hm.L(18.0f);
                        canvas.save();
                        brb.s0.setColor(brb.w0(null, this.I, false));
                        canvas.drawCircle(width, height, hm.L(11.33f) * d, brb.s0);
                        mn8 mn8Var2 = this.J;
                        if (mn8Var2 == null) {
                            mn8 mn8Var3 = new mn8(brb.Ck, brb.Dk, -1, -1, null);
                            this.J = mn8Var3;
                            mn8Var = mn8Var3;
                        } else {
                            mn8Var = mn8Var2;
                        }
                        mn8Var.d((int) (width - hm.L(10.0f)), 0.0f, (int) (height - hm.L(10.0f)), (int) (hm.L(10.0f) + width), 0.0f, (int) (hm.L(10.0f) + height));
                        canvas.drawCircle(width, height, hm.L(10.0f) * d, this.J.f);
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
                        int L = hm.L(53.0f);
                        int L2 = hm.L(59.0f);
                        canvas.save();
                        float f4 = this.n;
                        float f5 = L2;
                        float f6 = L;
                        canvas.scale(f4, f4, f5, f6);
                        brb.s0.setColor(brb.w0(null, this.I, false));
                        canvas.drawCircle(f5, f6, hm.L(7.0f), brb.s0);
                        brb.s0.setColor(brb.w0(null, brb.T8, false));
                        canvas.drawCircle(f5, f6, hm.L(5.0f), brb.s0);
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
            df0 df0Var = this.a;
            int measuredWidth = (df0Var.getMeasuredWidth() / 2) + df0Var.getLeft();
            int measuredHeight = (df0Var.getMeasuredHeight() / 2) + df0Var.getTop();
            brb.n0.setColor(brb.w0(null, brb.B5, false));
            brb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, hm.L(28.0f), brb.n0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(86.0f), TLObject.FLAG_30));
        this.s.a.D = hm.L(13.0f);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            kz2 kz2Var = this.s;
            if (kz2Var != null) {
                kz2Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
