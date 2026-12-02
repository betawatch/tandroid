// default package

import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm implements en, mi0, ed, mi7, ru2, xq5, a39, kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zm(int i, qt1 qt1Var, wn5 wn5Var, yq5 yq5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = qt1Var;
        this.b = wn5Var;
        this.e = yq5Var;
    }

    @Override // xq5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final qt1 qt1Var = (qt1) this.d;
        final wn5 wn5Var = (wn5) this.b;
        final yq5 yq5Var = (yq5) this.e;
        final int i = this.c;
        gl.d3(new Runnable() { // from class: de8
            @Override // java.lang.Runnable
            public final void run() {
                TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                TLRPC.InputFile inputFile3 = TLRPC.InputFile.this;
                if (inputFile3 != null) {
                    tL_photos_uploadProfilePhoto.file = inputFile3;
                    tL_photos_uploadProfilePhoto.flags |= 1;
                }
                TLRPC.InputFile inputFile4 = inputFile2;
                if (inputFile4 != null) {
                    tL_photos_uploadProfilePhoto.video = inputFile4;
                    int i2 = tL_photos_uploadProfilePhoto.flags;
                    tL_photos_uploadProfilePhoto.video_start_ts = d;
                    tL_photos_uploadProfilePhoto.flags = i2 | 6;
                }
                TLRPC.VideoSize videoSize2 = videoSize;
                if (videoSize2 != null) {
                    tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                    tL_photos_uploadProfilePhoto.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new qu0(i3, (Object) photoSize2, (Object) photoSize, (Object) qt1Var, (Object) wn5Var, (byte) 9));
                yq5Var.i();
            }
        });
    }

    @Override // a39
    public final void a(ri0 ri0Var, List list) {
        gl.d3(new se((Object) ri0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 10));
    }

    @Override // ru2
    public final void accept(Object obj) {
        jp jpVar = (jp) this.d;
        ((c37) obj).O(jpVar.b, (y27) jpVar.c, (od6) this.b, (mw6) this.e, this.c);
    }

    @Override // en
    public final void b(CharSequence charSequence) {
        gn gnVar = (gn) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = gnVar.j(this.c - ((int) Math.ceil(Math.min(gnVar.d, gnVar.j))), charSequence);
        dn dnVar = new dn(gnVar, j, gnVar.d, arrayList.size());
        dn dnVar2 = new dn(gnVar, j, gnVar.j, arrayList2.size());
        arrayList2.add(dnVar);
        arrayList.add(dnVar2);
        float f = gnVar.d;
        float f2 = dnVar.f;
        gnVar.d = f + f2;
        gnVar.j += f2;
        gnVar.f(dnVar);
        gnVar.g(dnVar2);
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        k1a k1aVar = (k1a) this.d;
        e eVar = (e) this.b;
        atb atbVar = (atb) this.e;
        ArrayList arrayList = k1aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (dgc.h(i2).p()) {
                if (!dgc.h(i2).p()) {
                    new op8(eVar, 24, true).show();
                    return true;
                }
                i1a i1aVar = ((j1a) view).a;
                if (i1aVar != null) {
                    i1aVar.p();
                }
                h1a h1aVar = (h1a) arrayList.get(i);
                hx5 K = hx5.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, ue6.M0(TextUtils.isEmpty(h1aVar.c) ? 2131745596 : 2131745584, null), new a76((Object) k1aVar, i2, (Object) h1aVar, (Object) atbVar, (byte) 25), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // xq5
    public final boolean d() {
        return true;
    }

    @Override // mi0
    public final void f(ri0 ri0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        vhc vhcVar = (vhc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pt8 pt8Var = (pt8) it.next();
            mt8 a = pt8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(pt8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        gl.d3(new rn0(chat, this.c, arrayList, vhcVar, (byte) 0));
    }

    @Override // xq5
    public final sh8 getCloseIntoObject() {
        return null;
    }

    @Override // xq5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // mi7
    public final void i(boolean z) {
        yk3 yk3Var = (yk3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView w3 = yk3Var.w3();
        int i = this.c;
        if (w3 != null) {
            w3.n(arrayList2, i == 102 ? 27 : 26, null, null, new fi3(yk3Var, i, arrayList2, z, hashSet), null);
        }
        yk3Var.A3(i == 103);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ed
    public final void r(hd hdVar, int i) {
        int i2;
        TL_bots.toggleUsername toggleusername;
        byte b = this.a;
        int i3 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        byte b2 = 1;
        switch (b) {
            case 2:
                final af1 af1Var = (af1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                jf1 jf1Var = af1Var.a;
                long j = jf1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    i2 = ((e) jf1Var).currentAccount;
                    toggleusername3.bot = fg7.s1(i2).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = jf1Var.getConnectionsManager();
                final int i4 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() { // from class: ye1
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        gl.d3(new ze1(af1.this, str, tLObject, i4, z2, tL_error, tL_username, z));
                    }
                });
                jf1Var.x.add(tL_username.username);
                ((ff1) view).setLoading(true);
                break;
            case 3:
                c33 c33Var = (c33) obj3;
                o51 o51Var = (o51) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!o51Var.R) {
                    o51Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(getgroupcallstreamrtmpurl, new a33(c33Var, o51Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                foa foaVar = (foa) obj3;
                z77 z77Var = (z77) obj;
                hd[] hdVarArr = {new hd(3, (atb) obj2, foaVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) z77Var.k.media;
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                tL_messages_editMessage.media = tL_inputMediaPoll;
                int i5 = this.c;
                tL_messages_editMessage.peer = fg7.s1(i5).j1(foaVar.m1);
                tL_messages_editMessage.id = z77Var.e1();
                tL_messages_editMessage.flags |= TLObject.FLAG_14;
                gl.e3(new xka(hdVarArr, i5, ConnectionsManager.getInstance(i5).sendRequest(tL_messages_editMessage, new kh((Object) foaVar, (Object) hdVarArr, i5, (Object) tL_messages_editMessage, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).c0((TL_account.Passkey) obj2, (String) obj, i3);
                break;
        }
    }

    @Override // xq5
    public final boolean x() {
        return false;
    }

    public /* synthetic */ zm(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ zm(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public /* synthetic */ zm(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public /* synthetic */ zm(ArrayList arrayList, TLRPC.Chat chat, int i, vhc vhcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = vhcVar;
    }

    @Override // xq5
    public final void U() {
    }

    @Override // xq5
    public final void I(float f) {
    }

    @Override // xq5
    public final void P(boolean z, boolean z2) {
    }
}
