// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y87 extends t99 {
    public final Context c;
    public final /* synthetic */ a97 d;

    public y87(a97 a97Var, Context context) {
        this.d = a97Var;
        this.c = context;
    }

    @Override // aa9
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 0) {
            return ((ll6) xa9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // aa9
    public final int b() {
        return this.d.R;
    }

    @Override // aa9
    public final int d(int i) {
        a97 a97Var = this.d;
        if (a97Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == a97Var.I || i == a97Var.P) {
            return 2;
        }
        if (i == a97Var.L) {
            return 3;
        }
        if (i == a97Var.M) {
            return 4;
        }
        if (i == a97Var.O) {
            return 5;
        }
        if (i == a97Var.Q) {
            return 6;
        }
        return i == a97Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = xa9Var.f;
        View view = xa9Var.a;
        byte b = 11;
        a97 a97Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                asb.Z(view, this.c, R.drawable.greydivider_bottom, brb.b7);
                return;
            }
            if (i7 == 2) {
                fh5 fh5Var = (fh5) view;
                if (i == a97Var.P) {
                    fh5Var.setTopMargin(9);
                    fh5Var.setPadding(0, 0, 0, hm.L(8.0f));
                    fh5Var.setText(nd6.a0("StatisticOverview", null, 2131744520, new Object[0]));
                    return;
                } else {
                    fh5Var.setTopMargin(11);
                    fh5Var.setPadding(0, 0, 0, 0);
                    fh5Var.setText(nd6.a0("PublicShares", null, 2131746278, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                a4b a4bVar = (a4b) view;
                a4bVar.e(a97Var.r, false);
                a4bVar.setLayoutParams(new ja9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    a4b a4bVar2 = (a4b) view;
                    a4bVar2.e(a97Var.s, false);
                    a4bVar2.setLayoutParams(new ja9(-1, -2));
                    return;
                }
                return;
            }
            z87 z87Var = (z87) view;
            TextView[] textViewArr = z87Var.a;
            TextView[] textViewArr2 = z87Var.b;
            a97 a97Var2 = z87Var.c;
            n4b n4bVar = a97Var2.f0;
            s67 s67Var = a97Var2.n;
            if (n4bVar != null) {
                i3 = n4bVar.d();
                i6 = n4bVar.a();
                i4 = n4bVar.c();
            } else {
                boolean w4 = s67Var.w4();
                TL_stories.StoryItem storyItem = s67Var.l;
                int i8 = w4 ? storyItem.views.views_count : s67Var.k.views;
                int i9 = s67Var.w4() ? storyItem.views.forwards_count : s67Var.k.forwards;
                if (s67Var.w4()) {
                    i5 = storyItem.views.reactions_count;
                } else if (s67Var.k.reactions != null) {
                    i5 = 0;
                    for (int i10 = 0; i10 < s67Var.k.reactions.results.size(); i10++) {
                        i5 += s67Var.k.reactions.results.get(i10).count;
                    }
                } else {
                    i3 = i8;
                    i4 = 0;
                    i6 = i9;
                }
                i3 = i8;
                i4 = i5;
                i6 = i9;
            }
            textViewArr[0].setText(hm.o0(i3, 0));
            textViewArr2[0].setText(nd6.M0(2131744518, null));
            textViewArr[1].setText(hm.o0(a97Var2.V, 0));
            textViewArr2[1].setText(nd6.a0("PublicShares", null, 2131746278, new Object[0]));
            textViewArr[2].setText(hm.o0(i4, 0));
            textViewArr2[2].setText(nd6.a0("Reactions", null, 2131746082, new Object[0]));
            TLRPC.ChatFull chatFull = a97Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i4 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(hm.o0(Math.max(0, i6 - a97Var2.V), 0));
            textViewArr2[3].setText(nd6.a0("PrivateShares", null, 2131746441, new Object[0]));
            z87Var.a();
            return;
        }
        ll6 ll6Var = (ll6) view;
        int i11 = a97Var.J;
        s67 s67Var2 = (i < i11 || i >= a97Var.K) ? null : (s67) a97Var.y.get(i - i11);
        TLRPC.Message message = s67Var2.k;
        TL_stories.StoryItem storyItem2 = s67Var2.l;
        long B0 = s67.B0(message);
        if (s67Var2.w4()) {
            TLObject Y1 = fh3.D(B0) ? a97Var.getMessagesController().Y1(Long.valueOf(B0)) : a97Var.getMessagesController().N0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            ll6Var.c(Y1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? nd6.M0(2131747831, null) : nd6.G(i2, "Views", new Object[0]), i != a97Var.K - 1);
            qx5 qx5Var = new qx5(this, s67Var2, b);
            ll6Var.r = storyItem2;
            ll6Var.a.setOnClickListener(qx5Var);
            return;
        }
        ll6Var.r = null;
        ll6Var.a.setOnClickListener(null);
        if (!fh3.D(B0)) {
            TLRPC.Chat N0 = a97Var.getMessagesController().N0(Long.valueOf(-B0));
            if (!de2.T(N0) || N0.megagroup) {
                int i12 = N0.participants_count;
                chat2 = N0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", nd6.G(i12, "Members", new Object[0]), nd6.G(s67Var2.k.views, "Views", new Object[0]));
                    chat = N0;
                }
            } else {
                format = nd6.G(s67Var2.k.views, "Views", new Object[0]);
                chat = N0;
            }
            if (chat == null) {
                ll6Var.c(chat, null, format, i != a97Var.K - 1);
                return;
            }
            return;
        }
        chat2 = a97Var.getMessagesController().Y1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        a97 a97Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                a97Var.getResourceProvider();
                view = new kfa(context, (mk9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new z87(a97Var, context);
                        view.setLayoutParams(new ja9(-1, -2));
                    } else if (i == 6) {
                        view = new y34(context, 16);
                        view.setLayoutParams(new ja9(-1, 16));
                    } else if (i != 7) {
                        view = new tc6(context, hm.L(40.0f), hm.L(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                og0 og0Var = new og0(a97Var.getResourceProvider());
                a97Var.d0 = og0Var;
                view = new x87(this, this.c, i2, og0Var, a97Var.getResourceProvider());
            } else {
                fh5 fh5Var = new fh5(this.c, brb.G6, 16, 11, false, a97Var.getResourceProvider());
                fh5Var.setHeight(43);
                view = fh5Var;
            }
        } else {
            ll6 ll6Var = new ll6(this.c, 6, 2, false, a97Var.getResourceProvider());
            ll6Var.setDividerColor(brb.d7);
            view = ll6Var;
        }
        return new e99(view);
    }
}
