// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wja extends kc9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ yja h;

    public wja(yja yjaVar, Context context) {
        this.h = yjaVar;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f != 1;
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

    @Override // rc9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // rc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        long j;
        if (od9Var.f == 0) {
            hka hkaVar = (hka) od9Var.a;
            if (i == 1 && this.d) {
                hkaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                yja yjaVar = this.h;
                TLRPC.Dialog dialog = yjaVar.t2;
                boolean z = E != null && yjaVar.L1.h((long) E.id) >= 0;
                zja zjaVar = hkaVar.b;
                int i2 = hkaVar.f;
                af0 af0Var = hkaVar.a;
                TextView textView = hkaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (M0.monoforum) {
                        j = 0;
                        textView.setText(yg7.s1(i2).A1(uh3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (ne2.p0(M0)) {
                        af0Var.setAnimatedEmojiDrawable(null);
                        af0Var.setImageDrawable(null);
                        long n = uh3.n(E.from_id);
                        if (uh3.D(n)) {
                            TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(n));
                            uub.X(textView, wtb.j5, hkaVar.h);
                            zjaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(ix2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            af0Var.g(X1, zjaVar);
                            af0Var.setRoundRadius(ol.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = yg7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            zjaVar.p(M02);
                            af0Var.g(M0, zjaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        af0Var.setImageDrawable(null);
                        af0Var.setAnimatedEmojiDrawable(new dm(13, xgc.t0, E.icon_emoji_id));
                    } else {
                        af0Var.setAnimatedEmojiDrawable(null);
                        gr4 gr4Var = new gr4(E.icon_color);
                        o66 o66Var = new o66(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        o66Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        o66Var.i = 1.8f;
                        po2 po2Var = new po2(gr4Var, o66Var, 0, 0);
                        po2Var.x = true;
                        af0Var.setImageDrawable(po2Var);
                    }
                    af0Var.setRoundRadius((M0 == null || !M0.forum || z) ? ol.M(28.0f) : ol.M(16.0f));
                    hkaVar.d = dialog.id;
                    hkaVar.e = E.id;
                }
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            hka hkaVar = new hka(context, this.h.H0);
            hkaVar.setLayoutParams(new ad9(-1, ol.M(100.0f)));
            view = hkaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new ad9(-1, a.getCurrentActionBarHeight()));
        }
        return new vb9(view);
    }
}
