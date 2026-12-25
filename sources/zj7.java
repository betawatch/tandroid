// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zj7 extends tn9 {
    public final Context c;
    public final /* synthetic */ bk7 d;

    public zj7(bk7 bk7Var, Context context) {
        this.d = bk7Var;
        this.c = context;
    }

    @Override // zn9
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 0) {
            return ((ww6) vo9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // zn9
    public final int b() {
        return this.d.U;
    }

    @Override // zn9
    public final int d(int i) {
        bk7 bk7Var = this.d;
        if (bk7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == bk7Var.L || i == bk7Var.S) {
            return 2;
        }
        if (i == bk7Var.O) {
            return 3;
        }
        if (i == bk7Var.P) {
            return 4;
        }
        if (i == bk7Var.R) {
            return 5;
        }
        if (i == bk7Var.T) {
            return 6;
        }
        return i == bk7Var.Q ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = vo9Var.f;
        View view = vo9Var.a;
        bk7 bk7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                f8c.Z(view, this.c, R.drawable.greydivider_bottom, d7c.V6);
                return;
            }
            if (i7 == 2) {
                tr5 tr5Var = (tr5) view;
                if (i == bk7Var.S) {
                    tr5Var.setTopMargin(9);
                    tr5Var.setPadding(0, 0, 0, cn.M(8.0f));
                    tr5Var.setText(uo6.a0("StatisticOverview", null, 2131744348, new Object[0]));
                    return;
                } else {
                    tr5Var.setTopMargin(11);
                    tr5Var.setPadding(0, 0, 0, 0);
                    tr5Var.setText(uo6.a0("PublicShares", null, 2131746147, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                xjb xjbVar = (xjb) view;
                xjbVar.e(bk7Var.r, false);
                xjbVar.setLayoutParams(new ho9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    xjb xjbVar2 = (xjb) view;
                    xjbVar2.e(bk7Var.s, false);
                    xjbVar2.setLayoutParams(new ho9(-1, -2));
                    return;
                }
                return;
            }
            ak7 ak7Var = (ak7) view;
            TextView[] textViewArr = ak7Var.a;
            TextView[] textViewArr2 = ak7Var.b;
            bk7 bk7Var2 = ak7Var.c;
            kkb kkbVar = bk7Var2.i0;
            qh7 qh7Var = bk7Var2.n;
            if (kkbVar != null) {
                i3 = kkbVar.d();
                i4 = kkbVar.a();
                i5 = kkbVar.c();
            } else {
                boolean I4 = qh7Var.I4();
                TL_stories.StoryItem storyItem = qh7Var.l;
                int i8 = I4 ? storyItem.views.views_count : qh7Var.k.views;
                int i9 = qh7Var.I4() ? storyItem.views.forwards_count : qh7Var.k.forwards;
                if (qh7Var.I4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (qh7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < qh7Var.k.reactions.results.size(); i10++) {
                        i6 += qh7Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(cn.p0(i3, 0));
            textViewArr2[0].setText(uo6.M0(2131744346, null));
            textViewArr[1].setText(cn.p0(bk7Var2.Y, 0));
            textViewArr2[1].setText(uo6.a0("PublicShares", null, 2131746147, new Object[0]));
            textViewArr[2].setText(cn.p0(i5, 0));
            textViewArr2[2].setText(uo6.a0("Reactions", null, 2131745951, new Object[0]));
            TLRPC.ChatFull chatFull = bk7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(cn.p0(Math.max(0, i4 - bk7Var2.Y), 0));
            textViewArr2[3].setText(uo6.a0("PrivateShares", null, 2131746310, new Object[0]));
            ak7Var.a();
            return;
        }
        ww6 ww6Var = (ww6) view;
        int i11 = bk7Var.M;
        qh7 qh7Var2 = (i < i11 || i >= bk7Var.N) ? null : (qh7) bk7Var.y.get(i - i11);
        TLRPC.Message message = qh7Var2.k;
        TL_stories.StoryItem storyItem2 = qh7Var2.l;
        long E0 = qh7.E0(message);
        if (qh7Var2.I4()) {
            TLObject b2 = im3.D(E0) ? bk7Var.getMessagesController().b2(Long.valueOf(E0)) : bk7Var.getMessagesController().O0(Long.valueOf(-E0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            ww6Var.c(b2, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? uo6.M0(2131747701, null) : uo6.G(i2, "Views", new Object[0]), i != bk7Var.N - 1);
            o46 o46Var = new o46(this, qh7Var2, (byte) 14);
            ww6Var.r = storyItem2;
            ww6Var.a.setOnClickListener(o46Var);
            return;
        }
        ww6Var.r = null;
        ww6Var.a.setOnClickListener(null);
        if (!im3.D(E0)) {
            TLRPC.Chat O0 = bk7Var.getMessagesController().O0(Long.valueOf(-E0));
            if (!fh2.T(O0) || O0.megagroup) {
                int i12 = O0.participants_count;
                chat2 = O0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", uo6.G(i12, "Members", new Object[0]), uo6.G(qh7Var2.k.views, "Views", new Object[0]));
                    chat = O0;
                }
            } else {
                format = uo6.G(qh7Var2.k.views, "Views", new Object[0]);
                chat = O0;
            }
            if (chat == null) {
                ww6Var.c(chat, null, format, i != bk7Var.N - 1);
                return;
            }
            return;
        }
        chat2 = bk7Var.getMessagesController().b2(Long.valueOf(E0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        bk7 bk7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                bk7Var.getResourceProvider();
                view = new qua(context, (hd9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new ak7(bk7Var, context);
                        view.setLayoutParams(new ho9(-1, -2));
                    } else if (i == 6) {
                        view = new s94(context, 16);
                        view.setLayoutParams(new ho9(-1, 16));
                    } else if (i != 7) {
                        view = new zn6(context, cn.M(40.0f), cn.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                ii0 ii0Var = new ii0(bk7Var.getResourceProvider());
                bk7Var.g0 = ii0Var;
                view = new yj7(this, this.c, i2, ii0Var, bk7Var.getResourceProvider());
            } else {
                tr5 tr5Var = new tr5(this.c, d7c.A6, 16, 11, false, bk7Var.getResourceProvider());
                tr5Var.setHeight(43);
                view = tr5Var;
            }
        } else {
            ww6 ww6Var = new ww6(6, 2, bk7Var.getResourceProvider(), this.c, false);
            ww6Var.setDividerColor(d7c.X6);
            view = ww6Var;
        }
        return new en9(view);
    }
}
