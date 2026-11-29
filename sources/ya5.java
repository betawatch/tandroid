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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ya5 extends t99 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final /* synthetic */ db5 N;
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

    public ya5(db5 db5Var, LaunchActivity launchActivity) {
        this.N = db5Var;
        this.c = launchActivity;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return (i == 3 || i == 4 || i == 5 || i == 6) ? false : true;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        db5 db5Var = this.N;
        ArrayList arrayList = db5Var.j2;
        be2 be2Var = db5Var.T2;
        if (be2Var == null || be2Var.k() || db5Var.l2) {
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.G = 0;
        this.M = db5Var.T2.d.h(s67.B1(db5Var.u2)) >= 0;
        if (db5Var.h1()) {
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
        if (!arrayList.isEmpty() && db5Var.H0() && db5Var.T2.b.participants_count > ye7.t1(db5Var.n1.a).m4.U0.f()) {
            int i4 = this.G;
            this.G = i4 + 1;
            this.K = i4;
        }
        int i5 = this.G;
        this.d = i5;
        int size2 = db5Var.T2.g.size() + i5;
        this.G = size2;
        this.e = size2;
        if (db5Var.T2.j.isEmpty()) {
            this.f = -1;
            this.h = -1;
        } else {
            int i6 = this.G;
            this.f = i6;
            int size3 = db5Var.T2.j.size() + i6;
            this.G = size3;
            this.h = size3;
        }
        if (db5Var.T2.m.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i7 = this.G;
            this.n = i7;
            int size4 = db5Var.T2.m.size() + i7;
            this.G = size4;
            this.r = size4;
        }
        if (db5Var.T2.l.isEmpty()) {
            this.s = -1;
            this.w = -1;
        } else {
            int i8 = this.G;
            this.s = i8;
            int size5 = db5Var.T2.l.size() + i8;
            this.G = size5;
            this.w = size5;
        }
        if (db5Var.h1()) {
            int i9 = this.G;
            this.y = i9;
            this.G = i9 + 2;
            this.E = i9 + 1;
        } else if (((!de2.T(db5Var.S2) || ((chat2 = db5Var.S2) != null && chat2.megagroup)) && de2.B(db5Var.S2)) || (de2.T(db5Var.S2) && (chat = db5Var.S2) != null && !chat.megagroup && de2.t0(chat))) {
            int i10 = this.G;
            this.G = i10 + 1;
            this.x = i10;
        }
        int i11 = this.G;
        this.G = i11 + 1;
        this.F = i11;
    }

    @Override // aa9
    public final int b() {
        return this.G;
    }

    @Override // aa9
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

    @Override // aa9
    public final void f() {
        E();
        super.f();
    }

    @Override // aa9
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override // aa9
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override // aa9
    public final void l(int i, int i2) {
        E();
        super.l(i, i2);
    }

    @Override // aa9
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override // aa9
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override // aa9
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        TLRPC.Chat chat;
        TLRPC.GroupCallParticipant groupCallParticipant;
        oa5 oa5Var;
        Long l;
        boolean z;
        boolean z2;
        boolean z3;
        ce2 ce2Var;
        oa5 oa5Var2;
        db5 db5Var = this.N;
        ArrayList arrayList = db5Var.x2;
        ArrayList arrayList2 = db5Var.z2;
        ArrayList arrayList3 = db5Var.j2;
        ArrayList arrayList4 = db5Var.y2;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        TLRPC.FileLocation fileLocation = null;
        if (i2 == 0) {
            nd5 nd5Var = (nd5) view;
            if (i == this.y) {
                int v0 = brb.v0(brb.v6, db5Var.J0);
                nd5Var.a(v0, v0);
                nd5Var.b(R.drawable.msg_contact_add, nd6.M0(2131743045, null), true);
                return;
            } else {
                if (i == this.E) {
                    int v02 = brb.v0(brb.v6, db5Var.J0);
                    nd5Var.a(v02, v02);
                    nd5Var.b(R.drawable.msg_link2, nd6.M0(2131743040, null), false);
                    return;
                }
                int R0 = hm.R0(db5Var.H1.getTag() != null ? 1.0f : 0.0f, 1.0f, brb.w0(null, brb.ch, false), brb.w0(null, brb.fh, false));
                nd5Var.a(R0, R0);
                if (!de2.T(db5Var.S2) || (chat = db5Var.S2) == null || chat.megagroup || !de2.t0(chat)) {
                    nd5Var.b(R.drawable.msg_contact_add, nd6.M0(2131742993, null), false);
                    return;
                } else {
                    nd5Var.b(R.drawable.msg_link, nd6.M0(2131742956, null), false);
                    return;
                }
            }
        }
        if (i2 == 1) {
            td5 td5Var = (td5) view;
            int i3 = i - this.d;
            if (db5Var.l2) {
                if (i3 >= 0 && i3 < arrayList.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                }
                groupCallParticipant = null;
            } else {
                if (i3 >= 0 && i3 < db5Var.T2.g.size()) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) db5Var.T2.g.get(i3);
                }
                groupCallParticipant = null;
            }
            if (groupCallParticipant != null) {
                long B1 = s67.B1(groupCallParticipant.peer);
                long B12 = s67.B1(db5Var.u2);
                if (B1 == B12 && (oa5Var = db5Var.b4) != null) {
                    fileLocation = oa5Var.c;
                }
                float f = fileLocation != null ? db5Var.b4.a : 1.0f;
                boolean z4 = td5Var.getParticipant() != null && s67.B1(td5Var.getParticipant().peer) == B1;
                td5Var.e(db5Var.n1, groupCallParticipant, db5Var.T2, B12, fileLocation, z4);
                pd5 pd5Var = td5Var.y;
                pd5Var.setProgress(f);
                if (f < 1.0f) {
                    hm.T3(pd5Var, true, 1.0f, true, z4);
                    return;
                } else {
                    hm.T3(pd5Var, false, 1.0f, true, z4);
                    return;
                }
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 4) {
                kb5 kb5Var = (kb5) view;
                ce2 participant = kb5Var.getParticipant();
                int i4 = i - this.H;
                kb5Var.a = db5Var.m1.i(i);
                if (db5Var.l2) {
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        ce2Var = (ce2) arrayList4.get(i4);
                    }
                    ce2Var = null;
                } else {
                    if (i4 >= 0 && i4 < arrayList3.size()) {
                        ce2Var = (ce2) arrayList3.get(i4);
                    }
                    ce2Var = null;
                }
                if (ce2Var != null) {
                    if (s67.B1(ce2Var.a.peer) == s67.B1(db5Var.u2) && (oa5Var2 = db5Var.b4) != null) {
                        fileLocation = oa5Var2.c;
                    }
                    if (fileLocation != null) {
                        float f2 = db5Var.b4.a;
                    }
                    if (kb5Var.getParticipant() != null) {
                        kb5Var.getParticipant().equals(ce2Var);
                    }
                    kb5Var.d = ce2Var;
                }
                if (participant == null || participant.equals(ce2Var) || !kb5Var.e || kb5Var.getRenderer() == null) {
                    return;
                }
                db5Var.F0(kb5Var, false);
                db5Var.F0(kb5Var, true);
                return;
            }
            return;
        }
        lb5 lb5Var = (lb5) view;
        int i5 = i - this.f;
        int i6 = i - this.n;
        if (i6 < 0 || i6 >= db5Var.T2.m.size()) {
            int i7 = i - this.s;
            if (i7 < 0 || i7 >= db5Var.T2.l.size()) {
                if (db5Var.l2) {
                    if (i5 >= 0 && i5 < arrayList2.size()) {
                        l = (Long) arrayList2.get(i5);
                        z2 = false;
                        z3 = false;
                    }
                } else if (i5 >= 0 && i5 < db5Var.T2.j.size()) {
                    l = (Long) db5Var.T2.j.get(i5);
                    ae2 ae2Var = (ae2) db5Var.T2.k.get(l);
                    z = ae2Var != null && ae2Var.a();
                    z2 = false;
                    z3 = false;
                }
                z2 = false;
                z3 = false;
                z = false;
                l = null;
            } else {
                l = (Long) db5Var.T2.l.get(i - this.s);
                z3 = true;
                z2 = false;
                z = false;
            }
            if (l == null) {
                int i8 = db5Var.a;
                yoa yoaVar = lb5Var.c;
                yoa yoaVar2 = lb5Var.b;
                df0 df0Var = lb5Var.a;
                TLRPC.User Y1 = ye7.t1(i8).Y1(l);
                lb5Var.f = Y1;
                rc0 rc0Var = lb5Var.e;
                if (Y1 == null) {
                    rc0Var.f(21);
                } else {
                    rc0Var.q(Y1);
                }
                yoaVar2.l(nec.r(lb5Var.f), false);
                df0Var.getImageReceiver().d = i8;
                df0Var.g(lb5Var.f, rc0Var);
                yoaVar.l(nd6.M0(z3 ? 2131745159 : z2 ? 2131745160 : z ? 2131751757 : 2131748827, null), false);
                float f3 = 0.5f;
                df0Var.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                yoaVar2.setAlpha((z2 || z3) ? 0.5f : 1.0f);
                if (!z2 && !z3) {
                    f3 = 1.0f;
                }
                yoaVar.setAlpha(f3);
                ImageView imageView = lb5Var.d;
                if (!z2 && !z3) {
                    r9 = 1.0f;
                }
                imageView.setAlpha(r9);
                return;
            }
            return;
        }
        l = (Long) db5Var.T2.m.get(i - this.n);
        z2 = true;
        z3 = false;
        z = z3;
        if (l == null) {
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i == 1) {
                view2 = new va5(this, launchActivity);
            } else if (i == 2) {
                wa5 wa5Var = new wa5(launchActivity);
                wa5Var.n = brb.ih;
                Paint paint = new Paint();
                wa5Var.h = paint;
                paint.setColor(brb.w0(null, brb.Xg, false));
                wa5Var.e = new rc0((wqb) null);
                df0 df0Var = new df0(launchActivity);
                wa5Var.a = df0Var;
                df0Var.setRoundRadius(hm.L(24.0f));
                boolean z = nd6.a0;
                wa5Var.addView(df0Var, dve.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
                yoa yoaVar = new yoa(launchActivity);
                wa5Var.b = yoaVar;
                asb.W(yoaVar, brb.eh, null);
                yoaVar.setTypeface(hm.o());
                yoaVar.setTextSize(16);
                yoaVar.setGravity((nd6.a0 ? 5 : 3) | 48);
                boolean z2 = nd6.a0;
                wa5Var.addView(yoaVar, dve.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 54.0f : 67.0f, 10.0f, z2 ? 67.0f : 54.0f, 0.0f));
                yoa yoaVar2 = new yoa(launchActivity);
                wa5Var.c = yoaVar2;
                yoaVar2.setTextSize(15);
                yoaVar2.setGravity((nd6.a0 ? 5 : 3) | 48);
                yoaVar2.setTextColor(brb.w0(null, wa5Var.n, false));
                yoaVar2.l(nd6.M0(2131748827, null), false);
                boolean z3 = nd6.a0;
                wa5Var.addView(yoaVar2, dve.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 32.0f, z3 ? 67.0f : 54.0f, 0.0f));
                ImageView imageView = new ImageView(launchActivity);
                wa5Var.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.msg_invited);
                imageView.setImportantForAccessibility(2);
                imageView.setPadding(0, 0, hm.L(4.0f), 0);
                imageView.setColorFilter(new PorterDuffColorFilter(brb.w0(null, wa5Var.n, false), PorterDuff.Mode.MULTIPLY));
                wa5Var.addView(imageView, dve.d(48, -1.0f, (nd6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                wa5Var.setWillNotDraw(false);
                wa5Var.setFocusable(true);
                view = wa5Var;
            } else if (i == 4) {
                view2 = new xa5(this, launchActivity);
            } else if (i != 5) {
                db5 db5Var = this.N;
                if (i == 6) {
                    TextView textView = new TextView(launchActivity);
                    textView.setTextColor(-8682615);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(1);
                    textView.setPadding(0, 0, 0, hm.L(10.0f));
                    boolean W = de2.W(db5Var.S2);
                    k5 k5Var = db5Var.n1;
                    if (W) {
                        textView.setText(nd6.a0(null, null, 2131743069, nd6.G(ye7.t1(k5Var.a).m4.U0.f(), "Participants", new Object[0])));
                        view2 = textView;
                    } else {
                        textView.setText(nd6.a0(null, null, 2131742845, nd6.G(ye7.t1(k5Var.a).m4.U0.f(), "Members", new Object[0])));
                        view2 = textView;
                    }
                } else if (i != 7) {
                    view = new View(launchActivity);
                } else {
                    if (db5Var.i2 == null) {
                        db5Var.i2 = new ra5();
                    }
                    view2 = new tb(launchActivity, db5Var.i2);
                }
            } else {
                view = new w72(launchActivity, (byte) 9);
            }
            view = view2;
        } else {
            ua5 ua5Var = new ua5(launchActivity);
            ua5Var.h = 67;
            ua5Var.n = (byte) 18;
            Paint paint2 = new Paint();
            ua5Var.r = paint2;
            paint2.setColor(brb.w0(null, brb.Xg, false));
            ua5Var.e = (byte) 23;
            yoa yoaVar3 = new yoa(launchActivity);
            ua5Var.a = yoaVar3;
            asb.W(yoaVar3, brb.G6, null);
            yoaVar3.setTextSize(16);
            yoaVar3.setGravity(nd6.a0 ? 5 : 3);
            yoaVar3.setImportantForAccessibility(2);
            ua5Var.addView(yoaVar3);
            yoa yoaVar4 = new yoa(launchActivity);
            ua5Var.b = yoaVar4;
            asb.W(yoaVar4, brb.I6, null);
            yoaVar4.setTextSize(16);
            yoaVar4.setGravity(nd6.a0 ? 3 : 5);
            yoaVar4.setImportantForAccessibility(2);
            ua5Var.addView(yoaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            ua5Var.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            asb.s(imageView2, brb.m6, null, PorterDuff.Mode.MULTIPLY);
            ua5Var.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            ua5Var.d = imageView3;
            imageView3.setScaleType(scaleType);
            ua5Var.addView(imageView3);
            ua5Var.setFocusable(true);
            view = ua5Var;
        }
        return ow6.h(view, view, -1, -2);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        w95 w95Var = this.N.H1;
        int i = xa9Var.f;
        View view = xa9Var.a;
        if (i == 1) {
            td5 td5Var = (td5) view;
            int i2 = w95Var.getTag() != null ? brb.ih : brb.dh;
            td5Var.f(i2, brb.w0(null, i2, false));
            td5Var.setDrawDivider(xa9Var.b() != this.G - 2);
            return;
        }
        if (i == 2) {
            lb5 lb5Var = (lb5) view;
            int i3 = w95Var.getTag() != null ? brb.ih : brb.dh;
            lb5Var.a(i3, brb.w0(null, i3, false));
            lb5Var.setDrawDivider(xa9Var.b() != this.G - 2);
        }
    }
}
