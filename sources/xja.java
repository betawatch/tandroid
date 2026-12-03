// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xja extends lc9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ zja h;

    public xja(zja zjaVar, Context context) {
        this.h = zjaVar;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f != 1;
    }

    public final TLRPC.TL_forumTopic E(int i) {
        int i2 = i - 1;
        if (this.d) {
            i2 = i - 2;
        }
        ArrayList arrayList = this.f;
        if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return (TLRPC.TL_forumTopic) this.f.get(i2);
    }

    @Override // sc9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // sc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        long j;
        if (pd9Var.f == 0) {
            ika ikaVar = (ika) pd9Var.a;
            if (i == 1 && this.d) {
                ikaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                zja zjaVar = this.h;
                TLRPC.Dialog dialog = zjaVar.t2;
                boolean z = E != null && zjaVar.L1.h((long) E.id) >= 0;
                aka akaVar = ikaVar.b;
                int i2 = ikaVar.f;
                bf0 bf0Var = ikaVar.a;
                TextView textView = ikaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (M0.monoforum) {
                        j = 0;
                        textView.setText(ah7.s1(i2).A1(vh3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (oe2.p0(M0)) {
                        bf0Var.setAnimatedEmojiDrawable(null);
                        bf0Var.setImageDrawable(null);
                        long n = vh3.n(E.from_id);
                        if (vh3.D(n)) {
                            TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(n));
                            uub.X(textView, wtb.j5, ikaVar.h);
                            akaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(jx2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            bf0Var.g(X1, akaVar);
                            bf0Var.setRoundRadius(pl.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = ah7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            akaVar.p(M02);
                            bf0Var.g(M0, akaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        bf0Var.setImageDrawable(null);
                        bf0Var.setAnimatedEmojiDrawable(new em(13, ygc.t0, E.icon_emoji_id));
                    } else {
                        bf0Var.setAnimatedEmojiDrawable(null);
                        ir4 ir4Var = new ir4(E.icon_color);
                        q66 q66Var = new q66(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        q66Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        q66Var.i = 1.8f;
                        qo2 qo2Var = new qo2(ir4Var, q66Var, 0, 0);
                        qo2Var.x = true;
                        bf0Var.setImageDrawable(qo2Var);
                    }
                    bf0Var.setRoundRadius((M0 == null || !M0.forum || z) ? pl.M(28.0f) : pl.M(16.0f));
                    ikaVar.d = dialog.id;
                    ikaVar.e = E.id;
                }
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            ika ikaVar = new ika(context, this.h.H0);
            ikaVar.setLayoutParams(new bd9(-1, pl.M(100.0f)));
            view = ikaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new bd9(-1, a.getCurrentActionBarHeight()));
        }
        return new wb9(view);
    }
}
