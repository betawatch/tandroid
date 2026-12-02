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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class y7a extends la {
    public final stb d;
    public final Context e;
    public mc9 f;
    public ArrayList n;
    public boolean s;
    public h95 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public y7a(stb stbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = stbVar;
        bn9 bn9Var = new bn9(this, (byte) 4);
        pj7 a0 = pj7.a0(ygc.t0);
        a0.a.c(new w30(a0, bn9Var, (byte) 8));
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = zg7.s1(ygc.t0).N0(chat.id);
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

    @Override // sc9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // sc9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((x7a) arrayList.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        x7a x7aVar = (x7a) arrayList.get(i);
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            p8a p8aVar = (p8a) view;
            x7aVar.getClass();
            TLRPC.User user = x7aVar.c;
            if (user != null) {
                p8aVar.setUser(user);
                String str = x7aVar.g;
                if (str != null) {
                    p8aVar.setSubtitle(str);
                    vub.W(p8aVar.e, xtb.r5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = x7aVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        p8aVar.setUser(ygc.h(ygc.t0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        p8aVar.setUser(zg7.s1(ygc.t0).X1(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat M0 = zg7.s1(ygc.t0).M0(Long.valueOf(inputPeer.chat_id));
                        p8aVar.h(F(M0), M0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat M02 = zg7.s1(ygc.t0).M0(Long.valueOf(inputPeer.channel_id));
                        p8aVar.h(F(M02), M02);
                    }
                }
            }
            p8aVar.c(x7aVar.j, false);
            p8aVar.i(false, 1.0f);
            int i5 = i + 1;
            p8aVar.setDivider(i5 >= this.n.size() || ((x7a) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((x7a) this.n.get(i5)).a == 7) {
                p8aVar.setDivider(false);
            }
            p8aVar.setOptions(x7aVar.m);
            phc phcVar = x7aVar.n;
            phc phcVar2 = x7aVar.o;
            ImageView imageView = p8aVar.G;
            ImageView imageView2 = p8aVar.E;
            boolean z2 = phcVar != null;
            p8aVar.y = z2;
            imageView2.setVisibility((z2 && p8aVar.H) ? 0 : 8);
            imageView2.setOnClickListener(phcVar);
            z = phcVar2 != null;
            p8aVar.F = z;
            if (z && p8aVar.H) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(phcVar2);
            p8aVar.g(this.E, false);
            return;
        }
        if (i3 == 6) {
            g8a g8aVar = (g8a) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((x7a) this.n.get(i2)).a != 7;
            g8aVar.w = x7aVar.e;
            g8aVar.f();
            g8aVar.setDivider(z);
            g8aVar.c(x7aVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = x7aVar.k;
            if (i6 < 0) {
                i6 = (int) (ol.q.y * 0.3f);
            }
            view.setLayoutParams(new bd9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((i8a) view).setLetter(x7aVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((t8b) view).b.getImageReceiver().w0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                qqb qqbVar = (qqb) view;
                qqbVar.g(xtb.v6, xtb.u6);
                qqbVar.o(x7aVar.i, x7aVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == x7aVar.p) {
                        return;
                    }
                    ol.C2(x7aVar.p);
                    frameLayout.addView(x7aVar.p, tye.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        h95 h95Var = (h95) view;
        if (TextUtils.equals(h95Var.getText(), x7aVar.f)) {
            String str2 = x7aVar.g;
            if (str2 == null) {
                str2 = "";
            }
            h95Var.a(str2, x7aVar.l);
        } else {
            h95Var.setText(sx3.p(x7aVar.f, h95Var.getTextView(), null));
            if (!TextUtils.isEmpty(x7aVar.g)) {
                String str3 = x7aVar.g;
                aob aobVar = x7aVar.l;
                zi ziVar = h95Var.b;
                ziVar.c(str3, false, true);
                ziVar.setOnClickListener(aobVar);
                ziVar.setVisibility(0);
            }
        }
        this.w = h95Var;
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View h95Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new p8a(this.e, this.x, this.y, this.d, this.s);
        } else {
            stb stbVar = this.d;
            if (i == 5) {
                t8b t8bVar = new t8b(context, null, 1, stbVar);
                t8bVar.d.setText(pf6.M0(2131747885, null));
                t8bVar.e.setText(pf6.M0(2131745522, null));
                t8bVar.a.setTranslationY(ol.M(24.0f));
                view = t8bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    h95Var = new i8a(context, stbVar);
                    h95Var.setTag(-33024);
                    if (z) {
                        h95Var.setBackground(null);
                    }
                } else if (i == 6) {
                    h95Var = new g8a(context, stbVar);
                    h95Var.setTag(-33024);
                    if (z) {
                        h95Var.setBackground(null);
                    }
                } else if (i == 8) {
                    h95Var = new h95(context, stbVar);
                    h95Var.setTag(-33024);
                    if (z) {
                        h95Var.setBackground(null);
                    }
                } else if (i == 9) {
                    qqb qqbVar = new qqb(context, stbVar);
                    qqbVar.n = (byte) 16;
                    qqbVar.x = 19;
                    view = qqbVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = h95Var;
            }
        }
        return new wb9(view);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof p8a) {
            ((p8a) view).g(this.E, false);
        }
    }
}
