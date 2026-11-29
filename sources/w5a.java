// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.Date;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w5a extends ig0 implements tqb {
    public final ImageView E;
    public boolean F;
    public final ImageView G;
    public boolean H;
    public TLRPC.User I;
    public TLRPC.Chat J;
    public TL_stories.TL_myBoost K;
    public final w4b L;
    public int M;
    public final boolean[] s;
    public final vh2 w;
    public final ImageView x;
    public boolean y;

    public w5a(Context context, boolean z, boolean z2, wqb wqbVar, boolean z3) {
        super(context, wqbVar);
        this.s = new boolean[1];
        this.H = true;
        this.L = new w4b(this);
        this.d.setTypeface(hm.o());
        this.f.setVisibility(8);
        if (z2) {
            vh2 vh2Var = new vh2(21, wqbVar, context);
            this.w = vh2Var;
            vh2Var.b(brb.B5, brb.h5, brb.k7);
            vh2Var.setDrawUnchecked(false);
            vh2Var.setDrawBackgroundAsArc(3);
            boolean z4 = nd6.a0;
            addView(vh2Var, dve.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            vh2 vh2Var2 = new vh2(21, wqbVar, context);
            this.w = vh2Var2;
            if (z3) {
                vh2Var2.b(brb.i7, brb.j7, brb.C5);
            } else {
                vh2Var2.b(brb.B5, brb.j7, brb.C5);
            }
            vh2Var2.setDrawUnchecked(true);
            vh2Var2.setDrawBackgroundAsArc(10);
            addView(vh2Var2);
            vh2Var2.a(false, false);
            vh2Var2.setLayoutParams(dve.d(24, 24.0f, (nd6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = brb.rd;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView, i, wqbVar, mode);
        addView(imageView, dve.d(32, 32.0f, (nd6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = brb.Fi;
        asb.s(imageView2, i2, wqbVar, mode);
        boolean z5 = nd6.a0;
        addView(imageView2, dve.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.G = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        asb.s(imageView3, i2, wqbVar, mode);
        addView(imageView3, dve.d(32, 32.0f, (nd6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        imageView3.setVisibility(8);
    }

    public static String f(long j) {
        long j2 = j / 3600000;
        long j3 = j % 3600000;
        long j4 = j3 / 60000;
        long j5 = (j3 % 60000) / 1000;
        StringBuilder sb = new StringBuilder();
        if (j2 > 0) {
            sb.append(String.format("%02d", Long.valueOf(j2)));
            sb.append(":");
        }
        sb.append(String.format("%02d", Long.valueOf(j4)));
        sb.append(":");
        sb.append(String.format("%02d", Long.valueOf(j5)));
        return sb.toString();
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.z9));
    }

    @Override // ig0
    public final boolean b() {
        vh2 vh2Var = this.w;
        return vh2Var != null && vh2Var.getDrawUnchecked();
    }

    @Override // ig0
    public final void c(boolean z, boolean z2) {
        vh2 vh2Var = this.w;
        if (vh2Var == null || vh2Var.getVisibility() != 0) {
            return;
        }
        vh2Var.a(z, z2);
    }

    public final void g(boolean z, boolean z2) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        float f = 0.0f;
        ImageView imageView = this.E;
        ImageView imageView2 = this.G;
        if (!z2) {
            imageView.animate().cancel();
            imageView.setAlpha((z && this.y) ? 1.0f : 0.0f);
            imageView.setVisibility((z && this.y) ? 0 : 8);
            imageView2.animate().cancel();
            if (z && this.F) {
                f = 1.0f;
            }
            imageView2.setAlpha(f);
            imageView2.setVisibility((z && this.F) ? (byte) 0 : (byte) 8);
            return;
        }
        imageView.setVisibility(0);
        ViewPropertyAnimator alpha = imageView.animate().alpha((z && this.y) ? 1.0f : 0.0f);
        Runnable runnable = null;
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: u5a
            public final /* synthetic */ w5a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                w5a w5aVar = this.b;
                switch (b) {
                    case 0:
                        w5aVar.E.setVisibility(8);
                        break;
                    default:
                        w5aVar.G.setVisibility(8);
                        break;
                }
            }
        }).start();
        imageView2.setVisibility(0);
        ViewPropertyAnimator animate = imageView2.animate();
        if (z && this.F) {
            f = 1.0f;
        }
        ViewPropertyAnimator alpha2 = animate.alpha(f);
        if (!z || !this.F) {
            final byte b = 1;
            runnable = new Runnable(this) { // from class: u5a
                public final /* synthetic */ w5a b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    w5a w5aVar = this.b;
                    switch (b2) {
                        case 0:
                            w5aVar.E.setVisibility(8);
                            break;
                        default:
                            w5aVar.G.setVisibility(8);
                            break;
                    }
                }
            };
        }
        alpha2.withEndAction(runnable).start();
    }

    public TL_stories.TL_myBoost getBoost() {
        return this.K;
    }

    public TLRPC.Chat getChat() {
        return this.J;
    }

    public TLRPC.User getUser() {
        return this.I;
    }

    public final void h(int i, TLRPC.Chat chat) {
        String M0;
        this.x.setVisibility(8);
        this.J = chat;
        this.I = null;
        rc0 rc0Var = this.b;
        rc0Var.p(chat);
        int L = hm.L(de2.c0(chat) ? 12.0f : 20.0f);
        df0 df0Var = this.c;
        df0Var.setRoundRadius(L);
        df0Var.g(chat, rc0Var);
        String str = chat.title;
        fg0 fg0Var = this.d;
        fg0Var.k(str);
        fg0Var.i(null);
        if (i <= 0) {
            i = chat.participants_count;
        }
        boolean V = de2.V(chat);
        if (i >= 1) {
            M0 = nd6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = nd6.M0(V ? 2131751323 : 2131754872, null);
        }
        setSubtitle(M0);
        asb.W(this.e, brb.r5, this.a);
        i(false, i > 200 ? 0.3f : 1.0f);
    }

    public final void i(boolean z, float f) {
        vh2 vh2Var = this.w;
        if (vh2Var != null) {
            if (!z) {
                vh2Var.animate().cancel();
                vh2Var.setAlpha(f);
            } else if (Math.abs(vh2Var.getAlpha() - f) > 0.1d) {
                vh2Var.animate().cancel();
                vh2Var.animate().alpha(f).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.L.a.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.a.b();
    }

    public void setBoost(TL_stories.TL_myBoost tL_myBoost) {
        this.x.setVisibility(8);
        this.K = tL_myBoost;
        TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(-fh3.n(tL_myBoost.peer)));
        this.J = N0;
        rc0 rc0Var = this.b;
        rc0Var.p(N0);
        int L = hm.L(20.0f);
        df0 df0Var = this.c;
        df0Var.setRoundRadius(L);
        df0Var.g(this.J, rc0Var);
        String str = this.J.title;
        fg0 fg0Var = this.d;
        fg0Var.k(str);
        int i = brb.r5;
        wqb wqbVar = this.a;
        yoa yoaVar = this.e;
        asb.W(yoaVar, i, wqbVar);
        setSubtitle(nd6.a0(null, null, 2131753622, nd6.D0().n0().format(new Date(tL_myBoost.expires * 1000))));
        int i2 = tL_myBoost.cooldown_until_date;
        if (i2 <= 0) {
            fg0Var.setAlpha(1.0f);
            yoaVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(nd6.a0(null, null, 2131753555, f((i2 * 1000) - System.currentTimeMillis())));
            fg0Var.setAlpha(0.65f);
            yoaVar.setAlpha(0.65f);
            i(false, 0.3f);
        }
    }

    public void setOptions(View.OnClickListener onClickListener) {
        ImageView imageView = this.x;
        if (onClickListener == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setUser(TLRPC.User user) {
        this.x.setVisibility(8);
        this.I = user;
        this.J = null;
        rc0 rc0Var = this.b;
        rc0Var.q(user);
        int L = hm.L(20.0f);
        df0 df0Var = this.c;
        df0Var.setRoundRadius(L);
        df0Var.g(user, rc0Var);
        String r = nec.r(user);
        fg0 fg0Var = this.d;
        fg0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (nec.v(user)) {
            int i = user.bot_active_users;
            if (i > 0) {
                setSubtitle(nd6.H(',', "BotUsers", i));
            } else {
                setSubtitle(nd6.M0(2131753117, null));
            }
        } else {
            setSubtitle(nd6.d0(aec.t0, user, zArr, null));
        }
        asb.W(this.e, zArr[0] ? brb.n5 : brb.r5, this.a);
        vh2 vh2Var = this.w;
        if (vh2Var != null) {
            vh2Var.setAlpha(1.0f);
        }
        int w0 = brb.w0(null, brb.z9, false);
        this.M = w0;
        fg0Var.i(this.L.a(user, w0, false));
    }

    @Override // tqb
    public final void updateColors() {
        w4b w4bVar;
        fg0 fg0Var;
        int w0;
        try {
            if (this.I == null || (w4bVar = this.L) == null || (fg0Var = this.d) == null || (w0 = brb.w0(null, brb.z9, false)) == this.M) {
                return;
            }
            this.M = w0;
            w4bVar.a(this.I, w0, false);
            fg0Var.invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
