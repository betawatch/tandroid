// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class xx4 extends zf9 {
    public boolean d;
    public String f;
    public String h;
    public TLRPC.User n;
    public boolean r;
    public final /* synthetic */ yx4 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final il4 w = new il4(this, (byte) 12);

    public xx4(yx4 yx4Var) {
        this.x = yx4Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (this.d) {
            return;
        }
        this.d = true;
        F(true);
        ij7 s1 = ij7.s1(i);
        String str = s1.s3;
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
            this.e = ConnectionsManager.getInstance(i).sendRequest(tL_contacts_resolveUsername, new lz3(this, s1, (byte) 7));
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
        this.e = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, new fa1((byte) 4, this, TextUtils.isEmpty(str4)));
    }

    public abstract void F(boolean z);

    @Override // fg9
    public final int b() {
        return this.c.size();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        mf0 mf0Var = (mf0) bh9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            mf0Var.n(qt5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
            return;
        }
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            mf0Var.n(qt5.i(uf4.x(photo.sizes, ov7.q5, false, null, false), photo), "200_200", colorDrawable, null);
        } else {
            if (!(tLObject instanceof TLRPC.BotInlineResult)) {
                mf0Var.c();
                return;
            }
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) tLObject;
            TLRPC.WebDocument webDocument = botInlineResult.thumb;
            if (webDocument != null) {
                mf0Var.n(qt5.g(webDocument.url), "200_200", colorDrawable, botInlineResult);
            } else {
                mf0Var.c();
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        return new kf9(new wx4(this.x.getContext(), (byte) 0));
    }
}
