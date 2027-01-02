// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y1a extends oa {
    public final ave d;
    public final Context e;
    public a89 f;
    public ArrayList n;
    public boolean s;
    public u85 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public y1a(ave aveVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = aveVar;
        tg9 tg9Var = new tg9(this, (byte) 5);
        hg7 c0 = hg7.c0(yhf.w0);
        c0.a.b(new d20(c0, tg9Var, (byte) 11));
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(jlb jlbVar) {
        Integer num;
        int i;
        nlb P0 = rd7.w1(yhf.w0).P0(jlbVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.r;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(jlbVar.id))) == null) ? jlbVar.participants_count : num.intValue();
    }

    public final void G() {
        ArrayList arrayList = this.n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        g(this.n.size() - 1);
    }

    @Override // d89
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // d89
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((x1a) arrayList.get(i)).a;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        x1a x1aVar = (x1a) arrayList.get(i);
        int i3 = z89Var.f;
        View view = z89Var.a;
        int i4 = 8;
        if (i3 == 3) {
            p2a p2aVar = (p2a) view;
            x1aVar.getClass();
            w8d w8dVar = x1aVar.c;
            if (w8dVar != null) {
                p2aVar.setUser(w8dVar);
                String str = x1aVar.g;
                if (str != null) {
                    p2aVar.setSubtitle(str);
                    fwe.W(p2aVar.e, eve.l5, this.d);
                }
            } else {
                r2c r2cVar = x1aVar.d;
                if (r2cVar != null) {
                    if (r2cVar instanceof a3c) {
                        p2aVar.setUser(yhf.h(yhf.w0).f());
                    } else if (r2cVar instanceof b3c) {
                        p2aVar.setUser(rd7.w1(yhf.w0).b2(Long.valueOf(r2cVar.user_id)));
                    } else if (r2cVar instanceof x2c) {
                        jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(r2cVar.chat_id));
                        p2aVar.h(F(O0), O0);
                    } else if (r2cVar instanceof t2c) {
                        jlb O02 = rd7.w1(yhf.w0).O0(Long.valueOf(r2cVar.channel_id));
                        p2aVar.h(F(O02), O02);
                    }
                }
            }
            p2aVar.c(x1aVar.j, false);
            p2aVar.i(false, 1.0f);
            int i5 = i + 1;
            p2aVar.setDivider(i5 >= this.n.size() || ((x1a) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((x1a) this.n.get(i5)).a == 7) {
                p2aVar.setDivider(false);
            }
            p2aVar.setOptions(x1aVar.m);
            kif kifVar = x1aVar.n;
            kif kifVar2 = x1aVar.o;
            ImageView imageView = p2aVar.J;
            ImageView imageView2 = p2aVar.H;
            boolean z2 = kifVar != null;
            p2aVar.y = z2;
            imageView2.setVisibility((z2 && p2aVar.K) ? 0 : 8);
            imageView2.setOnClickListener(kifVar);
            z = kifVar2 != null;
            p2aVar.I = z;
            if (z && p2aVar.K) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(kifVar2);
            p2aVar.g(this.H, false);
            return;
        }
        if (i3 == 6) {
            g2a g2aVar = (g2a) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((x1a) this.n.get(i2)).a != 7;
            g2aVar.w = x1aVar.e;
            g2aVar.f();
            g2aVar.setDivider(z);
            g2aVar.c(x1aVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = x1aVar.k;
            if (i6 < 0) {
                i6 = (int) (pm.q.y * 0.3f);
            }
            view.setLayoutParams(new l89(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((i2a) view).setLetter(x1aVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((r0b) view).b.getImageReceiver().u0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                wre wreVar = (wre) view;
                wreVar.g(eve.p6, eve.o6);
                wreVar.o(x1aVar.i, x1aVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == x1aVar.p) {
                        return;
                    }
                    pm.F2(x1aVar.p);
                    frameLayout.addView(x1aVar.p, f2i.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        u85 u85Var = (u85) view;
        if (TextUtils.equals(u85Var.getText(), x1aVar.f)) {
            String str2 = x1aVar.g;
            if (str2 == null) {
                str2 = "";
            }
            u85Var.a(str2, x1aVar.l);
        } else {
            u85Var.setText(lw3.q(x1aVar.f, u85Var.getTextView(), null));
            if (!TextUtils.isEmpty(x1aVar.g)) {
                String str3 = x1aVar.g;
                ppe ppeVar = x1aVar.l;
                ek ekVar = u85Var.b;
                ekVar.c(str3, false, true);
                ekVar.setOnClickListener(ppeVar);
                ekVar.setVisibility(0);
            }
        }
        this.w = u85Var;
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View u85Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new p2a(this.e, this.x, this.y, this.d, this.s);
        } else {
            ave aveVar = this.d;
            if (i == 5) {
                r0b r0bVar = new r0b(context, null, 1, aveVar);
                r0bVar.d.setText(md6.M0(2131747703, null));
                r0bVar.e.setText(md6.M0(2131745336, null));
                r0bVar.a.setTranslationY(pm.M(24.0f));
                view = r0bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    u85Var = new i2a(context, aveVar);
                    u85Var.setTag(-33024);
                    if (z) {
                        u85Var.setBackground(null);
                    }
                } else if (i == 6) {
                    u85Var = new g2a(context, aveVar);
                    u85Var.setTag(-33024);
                    if (z) {
                        u85Var.setBackground(null);
                    }
                } else if (i == 8) {
                    u85Var = new u85(context, aveVar);
                    u85Var.setTag(-33024);
                    if (z) {
                        u85Var.setBackground(null);
                    }
                } else if (i == 9) {
                    wre wreVar = new wre(context, aveVar);
                    wreVar.n = (byte) 16;
                    wreVar.y = 19;
                    view = wreVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = u85Var;
            }
        }
        return new k79(view);
    }

    @Override // d89
    public final void y(z89 z89Var) {
        View view = z89Var.a;
        if (view instanceof p2a) {
            ((p2a) view).g(this.H, false);
        }
    }
}
