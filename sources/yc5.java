// default package

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yc5 extends kc9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ dd5 N;
    public final LaunchActivity c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public yc5(dd5 dd5Var, LaunchActivity launchActivity) {
        this.N = dd5Var;
        this.c = launchActivity;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        dd5 dd5Var = this.N;
        ArrayList arrayList = dd5Var.f2;
        le2 le2Var = dd5Var.P2;
        if (le2Var == null || le2Var.k() || dd5Var.h2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = dd5Var.P2.d.h(s87.B1(dd5Var.q2)) >= 0;
        if (dd5Var.b1()) {
            int i = this.G;
            this.G = i + 1;
            this.L = i;
        }
        int i2 = this.G;
        this.H = i2;
        int size = arrayList.size() + i2;
        this.G = size;
        this.I = size;
        if (arrayList.size() > 0) {
            int i3 = this.G;
            this.G = i3 + 1;
            this.J = i3;
        }
        if (!arrayList.isEmpty() && dd5Var.B0() && dd5Var.P2.b.participants_count > yg7.s1(dd5Var.j1.a).l4.W0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = dd5Var.P2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (dd5Var.P2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = dd5Var.P2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (dd5Var.P2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = dd5Var.P2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (dd5Var.P2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = dd5Var.P2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (dd5Var.b1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!ne2.T(dd5Var.O2) || ((chat2 = dd5Var.O2) != null && chat2.megagroup)) && ne2.B(dd5Var.O2)) || (ne2.T(dd5Var.O2) && (chat = dd5Var.O2) != null && !chat.megagroup && ne2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // rc9
    public final int b() {
        return this.G;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == this.F) {
            return 3;
        }
        if (i == this.x || i == this.y || i == this.E) {
            return 0;
        }
        if (i == this.J) {
            return 5;
        }
        if (i >= this.d && i < this.e) {
            return 1;
        }
        if (i >= this.H && i < this.I) {
            return 4;
        }
        if (i == this.K) {
            return 6;
        }
        return i == this.L ? 7 : 2;
    }

    @Override // rc9
    public final void f() {
        E();
        super.f();
    }

    @Override // rc9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // rc9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // rc9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // rc9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // rc9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // rc9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        nc5 nc5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        me2 me2Var;
        nc5 nc5Var2;
        dd5 dd5Var = this.N;
        ArrayList arrayList = dd5Var.t2;
        ArrayList arrayList2 = dd5Var.v2;
        ArrayList arrayList3 = dd5Var.f2;
        ArrayList arrayList4 = dd5Var.u2;
        int i2 = od9Var.f;
        View view = od9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            nf5 nf5Var = (nf5) view;
            if (i == this.y) {
                int v0 = wtb.v0(wtb.v6, dd5Var.H0);
                nf5Var.a(v0, v0);
                nf5Var.b(R.drawable.msg_contact_add, of6.M0(2131743063, null), true);
                return;
            } else {
                if (i == this.E) {
                    int v02 = wtb.v0(wtb.v6, dd5Var.H0);
                    nf5Var.a(v02, v02);
                    nf5Var.b(R.drawable.msg_link2, of6.M0(2131743058, null), false);
                    return;
                }
                int S0 = ol.S0(dd5Var.D1.getTag() != null ? 1.0f : 0.0f, 1.0f, wtb.w0(null, wtb.ch, false), wtb.w0(null, wtb.fh, false));
                nf5Var.a(S0, S0);
                if (!ne2.T(dd5Var.O2) || (chat = dd5Var.O2) == null || chat.megagroup || !ne2.t0(chat)) {
                    nf5Var.b(R.drawable.msg_contact_add, of6.M0(2131743011, null), false);
                    return;
                } else {
                    nf5Var.b(R.drawable.msg_link, of6.M0(2131742974, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            tf5 tf5Var = (tf5) view;
            int i3 = i - this.d;
            if (dd5Var.h2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < dd5Var.P2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) dd5Var.P2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long B1 = s87.B1(groupCallParticipant.peer);
                long B12 = s87.B1(dd5Var.q2);
                if (B1 == B12 && (nc5Var = dd5Var.X3) != null) {
                    fileLocation = nc5Var.c;
                }
                float f = fileLocation != null ? dd5Var.X3.a : 1.0f;
                boolean z4 = tf5Var.getParticipant() != null && s87.B1(tf5Var.getParticipant().peer) == B1;
                tf5Var.e(dd5Var.j1, groupCallParticipant, dd5Var.P2, B12, fileLocation, z4);
                pf5 pf5Var = tf5Var.y;
                pf5Var.setProgress(f);
                if (f < 1.0f) {
                    ol.U3(pf5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    ol.U3(pf5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                kd5 kd5Var = (kd5) view;
                me2 participant = kd5Var.getParticipant();
                int i4 = i - this.H;
                kd5Var.a = dd5Var.i1.i(i);
                if (dd5Var.h2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        me2Var = (me2) arrayList4.get(i4);
                    }
                    me2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        me2Var = (me2) arrayList3.get(i4);
                    }
                    me2Var = null;
                }
                if (me2Var != null) {
                    if (s87.B1(me2Var.a.peer) == s87.B1(dd5Var.q2) && (nc5Var2 = dd5Var.X3) != null) {
                        fileLocation = nc5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = dd5Var.X3.a;
                    }
                    if (kd5Var.getParticipant() != null) {
                        kd5Var.getParticipant().equals(me2Var);
                    }
                    kd5Var.d = me2Var;
                }
                if (participant == null || participant.equals(me2Var) || !kd5Var.e || kd5Var.getRenderer() == null) {
                    return;
                }
                dd5Var.z0(kd5Var, false);
                dd5Var.z0(kd5Var, true);
                return;
            }
            return;
        }
        ld5 ld5Var = (ld5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= dd5Var.P2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= dd5Var.P2.l.size()) {
                if (dd5Var.h2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < dd5Var.P2.j.size()) {
                    l = (Long) dd5Var.P2.j.get(i5);
                    ke2 ke2Var = (ke2) dd5Var.P2.k.get(l);
                    z = ke2Var != null && ke2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) dd5Var.P2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = dd5Var.a;
                tra traVar = ld5Var.c;
                tra traVar2 = ld5Var.b;
                af0 af0Var = ld5Var.a;
                TLRPC.User X1 = yg7.s1(i8).X1(l);
                ld5Var.f = X1;
                oc0 oc0Var = ld5Var.e;
                if (X1 == null) {
                    oc0Var.f(21);
                } else {
                    oc0Var.q(X1);
                }
                traVar2.l(lhc.r(ld5Var.f), false);
                af0Var.getImageReceiver().d = i8;
                af0Var.g(ld5Var.f, oc0Var);
                traVar.l(of6.M0(z3 ? 2131745178 : z2 ? 2131745179 : z ? 2131751781 : 2131748851, null), false);
                float f3 = 0.5f;
                af0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                traVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                traVar.setAlpha(f3);
                ImageView imageView = ld5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) dd5Var.P2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new vc5(this, launchActivity);
            } else if (i == 2) {
                wc5 wc5Var = new wc5(launchActivity);
                wc5Var.n = wtb.ih;
                Paint paint = new Paint();
                wc5Var.h = paint;
                paint.setColor(wtb.w0(null, wtb.Xg, false));
                wc5Var.e = new oc0((rtb) null);
                af0 af0Var = new af0(launchActivity);
                wc5Var.a = af0Var;
                af0Var.setRoundRadius(ol.M(24.0f));
                boolean z = of6.a0;
                wc5Var.addView(af0Var, sye.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                tra traVar = new tra(launchActivity);
                wc5Var.b = traVar;
                uub.W(traVar, wtb.eh, null);
                traVar.setTypeface(ol.o());
                traVar.setTextSize(16);
                traVar.setGravity((of6.a0 ? 5 : 3) | 48);
                boolean z2 = of6.a0;
                wc5Var.addView(traVar, sye.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                tra traVar2 = new tra(launchActivity);
                wc5Var.c = traVar2;
                traVar2.setTextSize(15);
                traVar2.setGravity((of6.a0 ? 5 : 3) | 48);
                traVar2.setTextColor(wtb.w0(null, wc5Var.n, false));
                traVar2.l(of6.M0(2131748851, null), false);
                boolean z3 = of6.a0;
                wc5Var.addView(traVar2, sye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                wc5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, ol.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wc5Var.n, false), PorterDuff.Mode.MULTIPLY));
                wc5Var.addView(imageView, sye.d(48, -1.0f, (of6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                wc5Var.setWillNotDraw(false);
                wc5Var.setFocusable(true);
                view = wc5Var;
            } else if (i == 4) {
                view2 = new xc5(this, launchActivity);
            } else if (i != 5) {
                dd5 dd5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, ol.M(10.0f));
                    boolean W = ne2.W(dd5Var.O2);
                    k5 k5Var = dd5Var.j1;
                    if (W) {
                        textView.setText(of6.a0(null, null, 2131743087, of6.G(yg7.s1(k5Var.a).l4.W0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(of6.a0(null, null, 2131742863, of6.G(yg7.s1(k5Var.a).l4.W0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (dd5Var.e2 == null) {
                        dd5Var.e2 = new rc5();
                    }
                    view2 = new tb(launchActivity, dd5Var.e2);
                }
            } else {
                view = new h82(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            uc5 uc5Var = new uc5(launchActivity);
            uc5Var.h = 67;
            uc5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            uc5Var.r = paint2;
            paint2.setColor(wtb.w0(null, wtb.Xg, false));
            uc5Var.e = (byte) 23;
            tra traVar3 = new tra(launchActivity);
            uc5Var.a = traVar3;
            uub.W(traVar3, wtb.G6, null);
            traVar3.setTextSize(16);
            traVar3.setGravity(of6.a0 ? 5 : 3);
            traVar3.setImportantForAccessibility(2);
            uc5Var.addView(traVar3);
            tra traVar4 = new tra(launchActivity);
            uc5Var.b = traVar4;
            uub.W(traVar4, wtb.I6, null);
            traVar4.setTextSize(16);
            traVar4.setGravity(of6.a0 ? 3 : 5);
            traVar4.setImportantForAccessibility(2);
            uc5Var.addView(traVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            uc5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            uub.s(imageView2, wtb.m6, null, PorterDuff.Mode.MULTIPLY);
            uc5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            uc5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            uc5Var.addView(imageView3);
            uc5Var.setFocusable(true);
            view = uc5Var;
        }
        return my6.h(view, view, -1, -2);
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        wb5 wb5Var = this.N.D1;
        int i = od9Var.f;
        View view = od9Var.a;
        if (i == 1) {
            tf5 tf5Var = (tf5) view;
            int i2 = wb5Var.getTag() != null ? wtb.ih : wtb.dh;
            tf5Var.f(i2, wtb.w0(null, i2, false));
            tf5Var.setDrawDivider(od9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            ld5 ld5Var = (ld5) view;
            int i3 = wb5Var.getTag() != null ? wtb.ih : wtb.dh;
            ld5Var.a(i3, wtb.w0(null, i3, false));
            ld5Var.setDrawDivider(od9Var.b() != this.G - 2);
        }
    }
}
