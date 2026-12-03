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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x7a extends la {
    public final rtb d;
    public final Context e;
    public lc9 f;
    public ArrayList n;
    public boolean s;
    public g95 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public x7a(rtb rtbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = rtbVar;
        an9 an9Var = new an9(this, (byte) 4);
        oj7 a0 = oj7.a0(xgc.t0);
        a0.a.c(new w30(a0, an9Var, (byte) 8));
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = yg7.s1(xgc.t0).N0(chat.id);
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

    @Override // rc9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // rc9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((w7a) arrayList.get(i)).a;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        w7a w7aVar = (w7a) arrayList.get(i);
        int i3 = od9Var.f;
        View view = od9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            o8a o8aVar = (o8a) view;
            w7aVar.getClass();
            TLRPC.User user = w7aVar.c;
            if (user != null) {
                o8aVar.setUser(user);
                String str = w7aVar.g;
                if (str != null) {
                    o8aVar.setSubtitle(str);
                    uub.W(o8aVar.e, wtb.r5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = w7aVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        o8aVar.setUser(xgc.h(xgc.t0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        o8aVar.setUser(yg7.s1(xgc.t0).X1(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat M0 = yg7.s1(xgc.t0).M0(Long.valueOf(inputPeer.chat_id));
                        o8aVar.h(F(M0), M0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat M02 = yg7.s1(xgc.t0).M0(Long.valueOf(inputPeer.channel_id));
                        o8aVar.h(F(M02), M02);
                    }
                }
            }
            o8aVar.c(w7aVar.j, false);
            o8aVar.i(false, 1.0f);
            int i5 = i + 1;
            o8aVar.setDivider(i5 >= this.n.size() || ((w7a) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((w7a) this.n.get(i5)).a == 7) {
                o8aVar.setDivider(false);
            }
            o8aVar.setOptions(w7aVar.m);
            ohc ohcVar = w7aVar.n;
            ohc ohcVar2 = w7aVar.o;
            ImageView imageView = o8aVar.G;
            ImageView imageView2 = o8aVar.E;
            boolean z2 = ohcVar != null;
            o8aVar.y = z2;
            imageView2.setVisibility((z2 && o8aVar.H) ? 0 : 8);
            imageView2.setOnClickListener(ohcVar);
            z = ohcVar2 != null;
            o8aVar.F = z;
            if (z && o8aVar.H) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(ohcVar2);
            o8aVar.g(this.E, false);
            return;
        }
        if (i3 == 6) {
            f8a f8aVar = (f8a) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((w7a) this.n.get(i2)).a != 7;
            f8aVar.w = w7aVar.e;
            f8aVar.f();
            f8aVar.setDivider(z);
            f8aVar.c(w7aVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = w7aVar.k;
            if (i6 < 0) {
                i6 = (int) (ol.q.y * 0.3f);
            }
            view.setLayoutParams(new ad9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((h8a) view).setLetter(w7aVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((s8b) view).b.getImageReceiver().w0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                pqb pqbVar = (pqb) view;
                pqbVar.g(wtb.v6, wtb.u6);
                pqbVar.o(w7aVar.i, w7aVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == w7aVar.p) {
                        return;
                    }
                    ol.C2(w7aVar.p);
                    frameLayout.addView(w7aVar.p, sye.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        g95 g95Var = (g95) view;
        if (TextUtils.equals(g95Var.getText(), w7aVar.f)) {
            String str2 = w7aVar.g;
            if (str2 == null) {
                str2 = "";
            }
            g95Var.a(str2, w7aVar.l);
        } else {
            g95Var.setText(sx3.p(w7aVar.f, g95Var.getTextView(), null));
            if (!TextUtils.isEmpty(w7aVar.g)) {
                String str3 = w7aVar.g;
                znb znbVar = w7aVar.l;
                zi ziVar = g95Var.b;
                ziVar.c(str3, false, true);
                ziVar.setOnClickListener(znbVar);
                ziVar.setVisibility(0);
            }
        }
        this.w = g95Var;
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View g95Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new o8a(this.e, this.x, this.y, this.d, this.s);
        } else {
            rtb rtbVar = this.d;
            if (i == 5) {
                s8b s8bVar = new s8b(context, null, 1, rtbVar);
                s8bVar.d.setText(of6.M0(2131747885, null));
                s8bVar.e.setText(of6.M0(2131745522, null));
                s8bVar.a.setTranslationY(ol.M(24.0f));
                view = s8bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    g95Var = new h8a(context, rtbVar);
                    g95Var.setTag(-33024);
                    if (z) {
                        g95Var.setBackground(null);
                    }
                } else if (i == 6) {
                    g95Var = new f8a(context, rtbVar);
                    g95Var.setTag(-33024);
                    if (z) {
                        g95Var.setBackground(null);
                    }
                } else if (i == 8) {
                    g95Var = new g95(context, rtbVar);
                    g95Var.setTag(-33024);
                    if (z) {
                        g95Var.setBackground(null);
                    }
                } else if (i == 9) {
                    pqb pqbVar = new pqb(context, rtbVar);
                    pqbVar.n = (byte) 16;
                    pqbVar.x = 19;
                    view = pqbVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = g95Var;
            }
        }
        return new vb9(view);
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof o8a) {
            ((o8a) view).g(this.E, false);
        }
    }
}
