// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y4a extends ka {
    public final kqb d;
    public final Context e;
    public l99 f;
    public ArrayList n;
    public boolean s;
    public m65 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public y4a(kqb kqbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = kqbVar;
        ak9 ak9Var = new ak9(this, (byte) 4);
        rg7 a0 = rg7.a0(pdc.t0);
        a0.a.c(new z20(a0, ak9Var, (byte) 8));
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ce7.s1(pdc.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.r;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        ArrayList arrayList = this.n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        g(this.n.size() - 1);
    }

    @Override // r99
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // r99
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((x4a) arrayList.get(i)).a;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        x4a x4aVar = (x4a) arrayList.get(i);
        int i3 = na9Var.f;
        View view = na9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            p5a p5aVar = (p5a) view;
            x4aVar.getClass();
            TLRPC.User user = x4aVar.c;
            if (user != null) {
                p5aVar.setUser(user);
                String str = x4aVar.g;
                if (str != null) {
                    p5aVar.setSubtitle(str);
                    nrb.W(p5aVar.e, pqb.r5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = x4aVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        p5aVar.setUser(pdc.h(pdc.t0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        p5aVar.setUser(ce7.s1(pdc.t0).X1(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat M0 = ce7.s1(pdc.t0).M0(Long.valueOf(inputPeer.chat_id));
                        p5aVar.h(F(M0), M0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat M02 = ce7.s1(pdc.t0).M0(Long.valueOf(inputPeer.channel_id));
                        p5aVar.h(F(M02), M02);
                    }
                }
            }
            p5aVar.c(x4aVar.j, false);
            p5aVar.i(false, 1.0f);
            int i5 = i + 1;
            p5aVar.setDivider(i5 >= this.n.size() || ((x4a) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((x4a) this.n.get(i5)).a == 7) {
                p5aVar.setDivider(false);
            }
            p5aVar.setOptions(x4aVar.m);
            fec fecVar = x4aVar.n;
            fec fecVar2 = x4aVar.o;
            ImageView imageView = p5aVar.G;
            ImageView imageView2 = p5aVar.E;
            boolean z2 = fecVar != null;
            p5aVar.y = z2;
            imageView2.setVisibility((z2 && p5aVar.H) ? 0 : 8);
            imageView2.setOnClickListener(fecVar);
            z = fecVar2 != null;
            p5aVar.F = z;
            if (z && p5aVar.H) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(fecVar2);
            p5aVar.g(this.E, false);
            return;
        }
        if (i3 == 6) {
            g5a g5aVar = (g5a) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((x4a) this.n.get(i2)).a != 7;
            g5aVar.w = x4aVar.e;
            g5aVar.f();
            g5aVar.setDivider(z);
            g5aVar.c(x4aVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = x4aVar.k;
            if (i6 < 0) {
                i6 = (int) (gl.q.y * 0.3f);
            }
            view.setLayoutParams(new z99(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((i5a) view).setLetter(x4aVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((o5b) view).b.getImageReceiver().w0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                hnb hnbVar = (hnb) view;
                hnbVar.g(pqb.v6, pqb.u6);
                hnbVar.o(x4aVar.i, x4aVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == x4aVar.p) {
                        return;
                    }
                    gl.C2(x4aVar.p);
                    frameLayout.addView(x4aVar.p, que.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        m65 m65Var = (m65) view;
        if (TextUtils.equals(m65Var.getText(), x4aVar.f)) {
            String str2 = x4aVar.g;
            if (str2 == null) {
                str2 = "";
            }
            m65Var.a(str2, x4aVar.l);
        } else {
            m65Var.setText(yv3.p(x4aVar.f, m65Var.getTextView(), null));
            if (!TextUtils.isEmpty(x4aVar.g)) {
                String str3 = x4aVar.g;
                slb slbVar = x4aVar.l;
                ri riVar = m65Var.b;
                riVar.c(str3, false, true);
                riVar.setOnClickListener(slbVar);
                riVar.setVisibility(0);
            }
        }
        this.w = m65Var;
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View m65Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new p5a(this.e, this.x, this.y, this.d, this.s);
        } else {
            kqb kqbVar = this.d;
            if (i == 5) {
                o5b o5bVar = new o5b(context, null, 1, kqbVar);
                o5bVar.d.setText(sc6.M0(2131747890, null));
                o5bVar.e.setText(sc6.M0(2131745527, null));
                o5bVar.a.setTranslationY(gl.M(24.0f));
                view = o5bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    m65Var = new i5a(context, kqbVar);
                    m65Var.setTag(-33024);
                    if (z) {
                        m65Var.setBackground(null);
                    }
                } else if (i == 6) {
                    m65Var = new g5a(context, kqbVar);
                    m65Var.setTag(-33024);
                    if (z) {
                        m65Var.setBackground(null);
                    }
                } else if (i == 8) {
                    m65Var = new m65(context, kqbVar);
                    m65Var.setTag(-33024);
                    if (z) {
                        m65Var.setBackground(null);
                    }
                } else if (i == 9) {
                    hnb hnbVar = new hnb(context, kqbVar);
                    hnbVar.n = (byte) 16;
                    hnbVar.x = 19;
                    view = hnbVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = m65Var;
            }
        }
        return new v89(view);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof p5a) {
            ((p5a) view).g(this.E, false);
        }
    }
}
