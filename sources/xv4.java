// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class xv4 extends tb9 {
    public boolean d;
    public String f;
    public String h;
    public TLRPC.User n;
    public boolean r;
    public final /* synthetic */ yv4 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final lj4 w = new lj4(this, (byte) 12);

    public xv4(yv4 yv4Var) {
        this.x = yv4Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (this.d) {
            return;
        }
        this.d = true;
        F(true);
        fg7 s1 = fg7.s1(i);
        String str = s1.q3;
        if (this.n == null) {
            TLObject c2 = s1.c2(str);
            if (c2 instanceof TLRPC.User) {
                this.n = (TLRPC.User) c2;
            }
        }
        if (this.n == null) {
            if (this.r) {
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = str;
            this.e = ConnectionsManager.getInstance(i).sendRequest(tL_contacts_resolveUsername, new vx3(this, s1, (byte) 7));
            return;
        }
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.bot = s1.q1(this.n);
        String str2 = this.f;
        if (str2 == null) {
            str2 = "";
        }
        tL_messages_getInlineBotResults.query = str2;
        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        String str3 = this.h;
        String str4 = str3 != null ? str3 : "";
        tL_messages_getInlineBotResults.offset = str4;
        this.e = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, new e91((byte) 4, this, TextUtils.isEmpty(str4)));
    }

    public abstract void F(boolean z);

    @Override // cc9
    public final int b() {
        return this.c.size();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        ne0 ne0Var = (ne0) zc9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            ne0Var.n(iq5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
            return;
        }
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            ne0Var.n(iq5.i(ud4.x(photo.sizes, or7.q5, false, null, false), photo), "200_200", colorDrawable, null);
        } else {
            if (!(tLObject instanceof TLRPC.BotInlineResult)) {
                ne0Var.b();
                return;
            }
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) tLObject;
            TLRPC.WebDocument webDocument = botInlineResult.thumb;
            if (webDocument != null) {
                ne0Var.n(iq5.g(webDocument.url), "200_200", colorDrawable, botInlineResult);
            } else {
                ne0Var.b();
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        return new eb9(new wv4(this.x.getContext(), (byte) 0));
    }
}
