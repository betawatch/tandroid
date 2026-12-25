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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yja extends oa {
    public final z6c d;
    public final Context e;
    public un9 f;
    public ArrayList n;
    public boolean s;
    public rh5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public yja(z6c z6cVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = z6cVar;
        yw9 yw9Var = new yw9(this, (byte) 5);
        qs7 a0 = qs7.a0(yuc.w0);
        a0.a.b(new a30(a0, yw9Var, (byte) 11));
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull P0 = cq7.w1(yuc.w0).P0(chat.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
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

    @Override // zn9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // zn9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((xja) arrayList.get(i)).a;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        xja xjaVar = (xja) arrayList.get(i);
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            qka qkaVar = (qka) view;
            xjaVar.getClass();
            TLRPC.User user = xjaVar.c;
            if (user != null) {
                qkaVar.setUser(user);
                String str = xjaVar.g;
                if (str != null) {
                    qkaVar.setSubtitle(str);
                    f8c.W(qkaVar.e, d7c.l5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = xjaVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        qkaVar.setUser(yuc.h(yuc.w0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        qkaVar.setUser(cq7.w1(yuc.w0).b2(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(inputPeer.chat_id));
                        qkaVar.h(F(O0), O0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat O02 = cq7.w1(yuc.w0).O0(Long.valueOf(inputPeer.channel_id));
                        qkaVar.h(F(O02), O02);
                    }
                }
            }
            qkaVar.c(xjaVar.j, false);
            qkaVar.i(false, 1.0f);
            int i5 = i + 1;
            qkaVar.setDivider(i5 >= this.n.size() || ((xja) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((xja) this.n.get(i5)).a == 7) {
                qkaVar.setDivider(false);
            }
            qkaVar.setOptions(xjaVar.m);
            ovc ovcVar = xjaVar.n;
            ovc ovcVar2 = xjaVar.o;
            ImageView imageView = qkaVar.J;
            ImageView imageView2 = qkaVar.H;
            boolean z2 = ovcVar != null;
            qkaVar.y = z2;
            imageView2.setVisibility((z2 && qkaVar.K) ? 0 : 8);
            imageView2.setOnClickListener(ovcVar);
            z = ovcVar2 != null;
            qkaVar.I = z;
            if (z && qkaVar.K) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(ovcVar2);
            qkaVar.g(this.H, false);
            return;
        }
        if (i3 == 6) {
            hka hkaVar = (hka) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((xja) this.n.get(i2)).a != 7;
            hkaVar.w = xjaVar.e;
            hkaVar.f();
            hkaVar.setDivider(z);
            hkaVar.c(xjaVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = xjaVar.k;
            if (i6 < 0) {
                i6 = (int) (cn.q.y * 0.3f);
            }
            view.setLayoutParams(new ho9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((jka) view).setLetter(xjaVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((plb) view).b.getImageReceiver().v0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                w3c w3cVar = (w3c) view;
                w3cVar.g(d7c.p6, d7c.o6);
                w3cVar.o(xjaVar.i, xjaVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == xjaVar.p) {
                        return;
                    }
                    cn.F2(xjaVar.p);
                    frameLayout.addView(xjaVar.p, eff.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        rh5 rh5Var = (rh5) view;
        if (TextUtils.equals(rh5Var.getText(), xjaVar.f)) {
            String str2 = xjaVar.g;
            if (str2 == null) {
                str2 = "";
            }
            rh5Var.a(str2, xjaVar.l);
        } else {
            rh5Var.setText(s24.q(xjaVar.f, rh5Var.getTextView(), null));
            if (!TextUtils.isEmpty(xjaVar.g)) {
                String str3 = xjaVar.g;
                i1c i1cVar = xjaVar.l;
                nk nkVar = rh5Var.b;
                nkVar.c(str3, false, true);
                nkVar.setOnClickListener(i1cVar);
                nkVar.setVisibility(0);
            }
        }
        this.w = rh5Var;
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View rh5Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new qka(this.e, this.x, this.y, this.d, this.s);
        } else {
            z6c z6cVar = this.d;
            if (i == 5) {
                plb plbVar = new plb(context, null, 1, z6cVar);
                plbVar.d.setText(uo6.M0(2131747736, null));
                plbVar.e.setText(uo6.M0(2131745369, null));
                plbVar.a.setTranslationY(cn.M(24.0f));
                view = plbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    rh5Var = new jka(context, z6cVar);
                    rh5Var.setTag(-33024);
                    if (z) {
                        rh5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    rh5Var = new hka(context, z6cVar);
                    rh5Var.setTag(-33024);
                    if (z) {
                        rh5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    rh5Var = new rh5(context, z6cVar);
                    rh5Var.setTag(-33024);
                    if (z) {
                        rh5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    w3c w3cVar = new w3c(context, z6cVar);
                    w3cVar.n = (byte) 16;
                    w3cVar.y = 19;
                    view = w3cVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = rh5Var;
            }
        }
        return new en9(view);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof qka) {
            ((qka) view).g(this.H, false);
        }
    }
}
