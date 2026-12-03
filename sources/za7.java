// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class za7 extends kc9 {
    public final Context c;
    public final /* synthetic */ bb7 d;

    public za7(bb7 bb7Var, Context context) {
        this.d = bb7Var;
        this.c = context;
    }

    @Override // rc9
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 0) {
            return ((kn6) od9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // rc9
    public final int b() {
        return this.d.R;
    }

    @Override // rc9
    public final int d(int i) {
        bb7 bb7Var = this.d;
        if (bb7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == bb7Var.I || i == bb7Var.P) {
            return 2;
        }
        if (i == bb7Var.L) {
            return 3;
        }
        if (i == bb7Var.M) {
            return 4;
        }
        if (i == bb7Var.O) {
            return 5;
        }
        if (i == bb7Var.Q) {
            return 6;
        }
        return i == bb7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = od9Var.f;
        View view = od9Var.a;
        byte b = 11;
        bb7 bb7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                uub.Z(view, this.c, R.drawable.greydivider_bottom, wtb.b7);
                return;
            }
            if (i7 == 2) {
                fj5 fj5Var = (fj5) view;
                if (i == bb7Var.P) {
                    fj5Var.setTopMargin(9);
                    fj5Var.setPadding(0, 0, 0, ol.M(8.0f));
                    fj5Var.setText(of6.a0("StatisticOverview", null, 2131744538, new Object[0]));
                    return;
                } else {
                    fj5Var.setTopMargin(11);
                    fj5Var.setPadding(0, 0, 0, 0);
                    fj5Var.setText(of6.a0("PublicShares", null, 2131746297, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                y6b y6bVar = (y6b) view;
                y6bVar.e(bb7Var.r, false);
                y6bVar.setLayoutParams(new ad9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    y6b y6bVar2 = (y6b) view;
                    y6bVar2.e(bb7Var.s, false);
                    y6bVar2.setLayoutParams(new ad9(-1, -2));
                    return;
                }
                return;
            }
            ab7 ab7Var = (ab7) view;
            TextView[] textViewArr = ab7Var.a;
            TextView[] textViewArr2 = ab7Var.b;
            bb7 bb7Var2 = ab7Var.c;
            l7b l7bVar = bb7Var2.f0;
            s87 s87Var = bb7Var2.n;
            if (l7bVar != null) {
                i3 = l7bVar.d();
                i6 = l7bVar.a();
                i4 = l7bVar.c();
            } else {
                boolean w4 = s87Var.w4();
                TL_stories.StoryItem storyItem = s87Var.l;
                int i8 = w4 ? storyItem.views.views_count : s87Var.k.views;
                int i9 = s87Var.w4() ? storyItem.views.forwards_count : s87Var.k.forwards;
                if (s87Var.w4()) {
                    i5 = storyItem.views.reactions_count;
                } else if (s87Var.k.reactions != null) {
                    i5 = 0;
                    for (int i10 = 0; i10 < s87Var.k.reactions.results.size(); i10++) {
                        i5 += s87Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(ol.p0(i3, 0));
            textViewArr2[0].setText(of6.M0(2131744536, null));
            textViewArr[1].setText(ol.p0(bb7Var2.V, 0));
            textViewArr2[1].setText(of6.a0("PublicShares", null, 2131746297, new Object[0]));
            textViewArr[2].setText(ol.p0(i4, 0));
            textViewArr2[2].setText(of6.a0("Reactions", null, 2131746101, new Object[0]));
            TLRPC.ChatFull chatFull = bb7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i4 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(ol.p0(Math.max(0, i6 - bb7Var2.V), 0));
            textViewArr2[3].setText(of6.a0("PrivateShares", null, 2131746460, new Object[0]));
            ab7Var.a();
            return;
        }
        kn6 kn6Var = (kn6) view;
        int i11 = bb7Var.J;
        s87 s87Var2 = (i < i11 || i >= bb7Var.K) ? null : (s87) bb7Var.y.get(i - i11);
        TLRPC.Message message = s87Var2.k;
        TL_stories.StoryItem storyItem2 = s87Var2.l;
        long B0 = s87.B0(message);
        if (s87Var2.w4()) {
            TLObject X1 = uh3.D(B0) ? bb7Var.getMessagesController().X1(Long.valueOf(B0)) : bb7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            kn6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? of6.M0(2131747850, null) : of6.G(i2, "Views", new Object[0]), i != bb7Var.K - 1);
            qz5 qz5Var = new qz5(this, s87Var2, b);
            kn6Var.r = storyItem2;
            kn6Var.a.setOnClickListener(qz5Var);
            return;
        }
        kn6Var.r = null;
        kn6Var.a.setOnClickListener(null);
        if (!uh3.D(B0)) {
            TLRPC.Chat M0 = bb7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!ne2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", of6.G(i12, "Members", new Object[0]), of6.G(s87Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = of6.G(s87Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                kn6Var.c(chat, null, format, i != bb7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = bb7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        bb7 bb7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                bb7Var.getResourceProvider();
                view = new eia(context, (cn9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new ab7(bb7Var, context);
                        view.setLayoutParams(new ad9(-1, -2));
                    } else if (i == 6) {
                        view = new w44(context, 16);
                        view.setLayoutParams(new ad9(-1, 16));
                    } else if (i != 7) {
                        view = new te6(context, ol.M(40.0f), ol.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                lg0 lg0Var = new lg0(bb7Var.getResourceProvider());
                bb7Var.d0 = lg0Var;
                view = new ya7(this, this.c, i2, lg0Var, bb7Var.getResourceProvider());
            } else {
                fj5 fj5Var = new fj5(this.c, wtb.G6, 16, 11, false, bb7Var.getResourceProvider());
                fj5Var.setHeight(43);
                view = fj5Var;
            }
        } else {
            kn6 kn6Var = new kn6(this.c, 6, 2, false, bb7Var.getResourceProvider());
            kn6Var.setDividerColor(wtb.d7);
            view = kn6Var;
        }
        return new vb9(view);
    }
}
