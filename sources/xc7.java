// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xc7 extends gf9 {
    public final Context c;
    public final /* synthetic */ zc7 d;

    public xc7(zc7 zc7Var, Context context) {
        this.d = zc7Var;
        this.c = context;
    }

    @Override // mf9
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 0) {
            return ((jp6) ig9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // mf9
    public final int b() {
        return this.d.R;
    }

    @Override // mf9
    public final int d(int i) {
        zc7 zc7Var = this.d;
        if (zc7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == zc7Var.I || i == zc7Var.P) {
            return 2;
        }
        if (i == zc7Var.L) {
            return 3;
        }
        if (i == zc7Var.M) {
            return 4;
        }
        if (i == zc7Var.O) {
            return 5;
        }
        if (i == zc7Var.Q) {
            return 6;
        }
        return i == zc7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = ig9Var.f;
        View view = ig9Var.a;
        zc7 zc7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                lxb.Z(view, this.c, R.drawable.greydivider_bottom, nwb.b7);
                return;
            }
            if (i7 == 2) {
                zk5 zk5Var = (zk5) view;
                if (i == zc7Var.P) {
                    zk5Var.setTopMargin(9);
                    zk5Var.setPadding(0, 0, 0, bm.M(8.0f));
                    zk5Var.setText(kh6.a0("StatisticOverview", null, 2131744485, new Object[0]));
                    return;
                } else {
                    zk5Var.setTopMargin(11);
                    zk5Var.setPadding(0, 0, 0, 0);
                    zk5Var.setText(kh6.a0("PublicShares", null, 2131746249, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                r9b r9bVar = (r9b) view;
                r9bVar.e(zc7Var.r, false);
                r9bVar.setLayoutParams(new uf9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    r9b r9bVar2 = (r9b) view;
                    r9bVar2.e(zc7Var.s, false);
                    r9bVar2.setLayoutParams(new uf9(-1, -2));
                    return;
                }
                return;
            }
            yc7 yc7Var = (yc7) view;
            TextView[] textViewArr = yc7Var.a;
            TextView[] textViewArr2 = yc7Var.b;
            zc7 zc7Var2 = yc7Var.c;
            eab eabVar = zc7Var2.f0;
            pa7 pa7Var = zc7Var2.n;
            if (eabVar != null) {
                i3 = eabVar.d();
                i4 = eabVar.a();
                i5 = eabVar.c();
            } else {
                boolean x4 = pa7Var.x4();
                TL_stories.StoryItem storyItem = pa7Var.l;
                int i8 = x4 ? storyItem.views.views_count : pa7Var.k.views;
                int i9 = pa7Var.x4() ? storyItem.views.forwards_count : pa7Var.k.forwards;
                if (pa7Var.x4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (pa7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < pa7Var.k.reactions.results.size(); i10++) {
                        i6 += pa7Var.k.reactions.results.get(i10).count;
                    }
                } else {
                    i3 = i8;
                    i4 = i9;
                    i5 = 0;
                }
                i3 = i8;
                i5 = i6;
                i4 = i9;
            }
            textViewArr[0].setText(bm.p0(i3, 0));
            textViewArr2[0].setText(kh6.M0(2131744483, null));
            textViewArr[1].setText(bm.p0(zc7Var2.V, 0));
            textViewArr2[1].setText(kh6.a0("PublicShares", null, 2131746249, new Object[0]));
            textViewArr[2].setText(bm.p0(i5, 0));
            textViewArr2[2].setText(kh6.a0("Reactions", null, 2131746053, new Object[0]));
            TLRPC.ChatFull chatFull = zc7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(bm.p0(Math.max(0, i4 - zc7Var2.V), 0));
            textViewArr2[3].setText(kh6.a0("PrivateShares", null, 2131746412, new Object[0]));
            yc7Var.a();
            return;
        }
        jp6 jp6Var = (jp6) view;
        int i11 = zc7Var.J;
        pa7 pa7Var2 = (i < i11 || i >= zc7Var.K) ? null : (pa7) zc7Var.y.get(i - i11);
        TLRPC.Message message = pa7Var2.k;
        TL_stories.StoryItem storyItem2 = pa7Var2.l;
        long B0 = pa7.B0(message);
        if (pa7Var2.x4()) {
            TLObject X1 = gi3.D(B0) ? zc7Var.getMessagesController().X1(Long.valueOf(B0)) : zc7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            jp6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? kh6.M0(2131747802, null) : kh6.G(i2, "Views", new Object[0]), i != zc7Var.K - 1);
            ix5 ix5Var = new ix5(this, pa7Var2, (byte) 14);
            jp6Var.r = storyItem2;
            jp6Var.a.setOnClickListener(ix5Var);
            return;
        }
        jp6Var.r = null;
        jp6Var.a.setOnClickListener(null);
        if (!gi3.D(B0)) {
            TLRPC.Chat M0 = zc7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!we2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", kh6.G(i12, "Members", new Object[0]), kh6.G(pa7Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = kh6.G(pa7Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                jp6Var.c(chat, null, format, i != zc7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = zc7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        zc7 zc7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                zc7Var.getResourceProvider();
                view = new ska(context, (op9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new yc7(zc7Var, context);
                        view.setLayoutParams(new uf9(-1, -2));
                    } else if (i == 6) {
                        view = new f54(context, 16);
                        view.setLayoutParams(new uf9(-1, 16));
                    } else if (i != 7) {
                        view = new pg6(context, bm.M(40.0f), bm.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                wg0 wg0Var = new wg0(zc7Var.getResourceProvider());
                zc7Var.d0 = wg0Var;
                view = new wc7(this, this.c, i2, wg0Var, zc7Var.getResourceProvider());
            } else {
                zk5 zk5Var = new zk5(this.c, nwb.G6, 16, 11, false, zc7Var.getResourceProvider());
                zk5Var.setHeight(43);
                view = zk5Var;
            }
        } else {
            jp6 jp6Var = new jp6(this.c, 6, 2, false, zc7Var.getResourceProvider());
            jp6Var.setDividerColor(nwb.d7);
            view = jp6Var;
        }
        return new re9(view);
    }
}
