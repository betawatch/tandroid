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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class zc5 extends lc9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ ed5 N;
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

    public zc5(ed5 ed5Var, LaunchActivity launchActivity) {
        this.N = ed5Var;
        this.c = launchActivity;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        ed5 ed5Var = this.N;
        ArrayList arrayList = ed5Var.f2;
        le2 le2Var = ed5Var.P2;
        if (le2Var == null || le2Var.k() || ed5Var.h2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = ed5Var.P2.d.h(t87.B1(ed5Var.q2)) >= 0;
        if (ed5Var.b1()) {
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
        if (!arrayList.isEmpty() && ed5Var.B0() && ed5Var.P2.b.participants_count > zg7.s1(ed5Var.j1.a).l4.V0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = ed5Var.P2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (ed5Var.P2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = ed5Var.P2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (ed5Var.P2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = ed5Var.P2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (ed5Var.P2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = ed5Var.P2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (ed5Var.b1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!ne2.T(ed5Var.O2) || ((chat2 = ed5Var.O2) != null && chat2.megagroup)) && ne2.B(ed5Var.O2)) || (ne2.T(ed5Var.O2) && (chat = ed5Var.O2) != null && !chat.megagroup && ne2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // sc9
    public final int b() {
        return this.G;
    }

    @Override // sc9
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

    @Override // sc9
    public final void f() {
        E();
        super.f();
    }

    @Override // sc9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // sc9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // sc9
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override // sc9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // sc9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // sc9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        oc5 oc5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        me2 me2Var;
        oc5 oc5Var2;
        ed5 ed5Var = this.N;
        ArrayList arrayList = ed5Var.t2;
        ArrayList arrayList2 = ed5Var.v2;
        ArrayList arrayList3 = ed5Var.f2;
        ArrayList arrayList4 = ed5Var.u2;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            of5 of5Var = (of5) view;
            if (i == this.y) {
                int v0 = xtb.v0(xtb.v6, ed5Var.H0);
                of5Var.a(v0, v0);
                of5Var.b(R.drawable.msg_contact_add, pf6.M0(2131743063, null), true);
                return;
            } else {
                if (i == this.E) {
                    int v02 = xtb.v0(xtb.v6, ed5Var.H0);
                    of5Var.a(v02, v02);
                    of5Var.b(R.drawable.msg_link2, pf6.M0(2131743058, null), false);
                    return;
                }
                int S0 = ol.S0(ed5Var.D1.getTag() != null ? 1.0f : 0.0f, 1.0f, xtb.w0(null, xtb.ch, false), xtb.w0(null, xtb.fh, false));
                of5Var.a(S0, S0);
                if (!ne2.T(ed5Var.O2) || (chat = ed5Var.O2) == null || chat.megagroup || !ne2.t0(chat)) {
                    of5Var.b(R.drawable.msg_contact_add, pf6.M0(2131743011, null), false);
                    return;
                } else {
                    of5Var.b(R.drawable.msg_link, pf6.M0(2131742974, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            uf5 uf5Var = (uf5) view;
            int i3 = i - this.d;
            if (ed5Var.h2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < ed5Var.P2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) ed5Var.P2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long B1 = t87.B1(groupCallParticipant.peer);
                long B12 = t87.B1(ed5Var.q2);
                if (B1 == B12 && (oc5Var = ed5Var.X3) != null) {
                    fileLocation = oc5Var.c;
                }
                float f = fileLocation != null ? ed5Var.X3.a : 1.0f;
                boolean z4 = uf5Var.getParticipant() != null && t87.B1(uf5Var.getParticipant().peer) == B1;
                uf5Var.e(ed5Var.j1, groupCallParticipant, ed5Var.P2, B12, fileLocation, z4);
                qf5 qf5Var = uf5Var.y;
                qf5Var.setProgress(f);
                if (f < 1.0f) {
                    ol.U3(qf5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    ol.U3(qf5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                ld5 ld5Var = (ld5) view;
                me2 participant = ld5Var.getParticipant();
                int i4 = i - this.H;
                ld5Var.a = ed5Var.i1.i(i);
                if (ed5Var.h2) {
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
                    if (t87.B1(me2Var.a.peer) == t87.B1(ed5Var.q2) && (oc5Var2 = ed5Var.X3) != null) {
                        fileLocation = oc5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = ed5Var.X3.a;
                    }
                    if (ld5Var.getParticipant() != null) {
                        ld5Var.getParticipant().equals(me2Var);
                    }
                    ld5Var.d = me2Var;
                }
                if (participant == null || participant.equals(me2Var) || !ld5Var.e || ld5Var.getRenderer() == null) {
                    return;
                }
                ed5Var.z0(ld5Var, false);
                ed5Var.z0(ld5Var, true);
                return;
            }
            return;
        }
        md5 md5Var = (md5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= ed5Var.P2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= ed5Var.P2.l.size()) {
                if (ed5Var.h2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < ed5Var.P2.j.size()) {
                    l = (Long) ed5Var.P2.j.get(i5);
                    ke2 ke2Var = (ke2) ed5Var.P2.k.get(l);
                    z = ke2Var != null && ke2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) ed5Var.P2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = ed5Var.a;
                ura uraVar = md5Var.c;
                ura uraVar2 = md5Var.b;
                af0 af0Var = md5Var.a;
                TLRPC.User X1 = zg7.s1(i8).X1(l);
                md5Var.f = X1;
                oc0 oc0Var = md5Var.e;
                if (X1 == null) {
                    oc0Var.f(21);
                } else {
                    oc0Var.q(X1);
                }
                uraVar2.l(mhc.r(md5Var.f), false);
                af0Var.getImageReceiver().d = i8;
                af0Var.g(md5Var.f, oc0Var);
                uraVar.l(pf6.M0(z3 ? 2131745178 : z2 ? 2131745179 : z ? 2131751781 : 2131748851, null), false);
                float f3 = 0.5f;
                af0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                uraVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                uraVar.setAlpha(f3);
                ImageView imageView = md5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) ed5Var.P2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new wc5(this, launchActivity);
            } else if (i == 2) {
                xc5 xc5Var = new xc5(launchActivity);
                xc5Var.n = xtb.ih;
                Paint paint = new Paint();
                xc5Var.h = paint;
                paint.setColor(xtb.w0(null, xtb.Xg, false));
                xc5Var.e = new oc0((stb) null);
                af0 af0Var = new af0(launchActivity);
                xc5Var.a = af0Var;
                af0Var.setRoundRadius(ol.M(24.0f));
                boolean z = pf6.a0;
                xc5Var.addView(af0Var, tye.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                ura uraVar = new ura(launchActivity);
                xc5Var.b = uraVar;
                vub.W(uraVar, xtb.eh, null);
                uraVar.setTypeface(ol.o());
                uraVar.setTextSize(16);
                uraVar.setGravity((pf6.a0 ? 5 : 3) | 48);
                boolean z2 = pf6.a0;
                xc5Var.addView(uraVar, tye.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                ura uraVar2 = new ura(launchActivity);
                xc5Var.c = uraVar2;
                uraVar2.setTextSize(15);
                uraVar2.setGravity((pf6.a0 ? 5 : 3) | 48);
                uraVar2.setTextColor(xtb.w0(null, xc5Var.n, false));
                uraVar2.l(pf6.M0(2131748851, null), false);
                boolean z3 = pf6.a0;
                xc5Var.addView(uraVar2, tye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                xc5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, ol.M(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(xtb.w0(null, xc5Var.n, false), PorterDuff.Mode.MULTIPLY));
                xc5Var.addView(imageView, tye.d(48, -1.0f, (pf6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                xc5Var.setWillNotDraw(false);
                xc5Var.setFocusable(true);
                view = xc5Var;
            } else if (i == 4) {
                view2 = new yc5(this, launchActivity);
            } else if (i != 5) {
                ed5 ed5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, ol.M(10.0f));
                    boolean W = ne2.W(ed5Var.O2);
                    k5 k5Var = ed5Var.j1;
                    if (W) {
                        textView.setText(pf6.a0(null, null, 2131743087, pf6.G(zg7.s1(k5Var.a).l4.V0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(pf6.a0(null, null, 2131742863, pf6.G(zg7.s1(k5Var.a).l4.V0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (ed5Var.e2 == null) {
                        ed5Var.e2 = new sc5();
                    }
                    view2 = new tb(launchActivity, ed5Var.e2);
                }
            } else {
                view = new h82(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            vc5 vc5Var = new vc5(launchActivity);
            vc5Var.h = 67;
            vc5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            vc5Var.r = paint2;
            paint2.setColor(xtb.w0(null, xtb.Xg, false));
            vc5Var.e = (byte) 23;
            ura uraVar3 = new ura(launchActivity);
            vc5Var.a = uraVar3;
            vub.W(uraVar3, xtb.G6, null);
            uraVar3.setTextSize(16);
            uraVar3.setGravity(pf6.a0 ? 5 : 3);
            uraVar3.setImportantForAccessibility(2);
            vc5Var.addView(uraVar3);
            ura uraVar4 = new ura(launchActivity);
            vc5Var.b = uraVar4;
            vub.W(uraVar4, xtb.I6, null);
            uraVar4.setTextSize(16);
            uraVar4.setGravity(pf6.a0 ? 3 : 5);
            uraVar4.setImportantForAccessibility(2);
            vc5Var.addView(uraVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            vc5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            vub.s(imageView2, xtb.m6, null, PorterDuff.Mode.MULTIPLY);
            vc5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            vc5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            vc5Var.addView(imageView3);
            vc5Var.setFocusable(true);
            view = vc5Var;
        }
        return ny6.h(view, view, -1, -2);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        xb5 xb5Var = this.N.D1;
        int i = pd9Var.f;
        View view = pd9Var.a;
        if (i == 1) {
            uf5 uf5Var = (uf5) view;
            int i2 = xb5Var.getTag() != null ? xtb.ih : xtb.dh;
            uf5Var.f(i2, xtb.w0(null, i2, false));
            uf5Var.setDrawDivider(pd9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            md5 md5Var = (md5) view;
            int i3 = xb5Var.getTag() != null ? xtb.ih : xtb.dh;
            md5Var.a(i3, xtb.w0(null, i3, false));
            md5Var.setDrawDivider(pd9Var.b() != this.G - 2);
        }
    }
}
