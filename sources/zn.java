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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn implements fo, kj0, vd, dl7, uv2, lt5, r69, xe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zn(int i, mu1 mu1Var, jq5 jq5Var, mt5 mt5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = mu1Var;
        this.b = jq5Var;
        this.e = mt5Var;
    }

    @Override // lt5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final mu1 mu1Var = (mu1) this.d;
        final jq5 jq5Var = (jq5) this.b;
        final mt5 mt5Var = (mt5) this.e;
        final int i = this.c;
        bm.f3(new Runnable() { // from class: nh8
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
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new nv0(i3, (Object) photoSize2, (Object) photoSize, (Object) mu1Var, (Object) jq5Var, (byte) 9));
                mt5Var.i();
            }
        });
    }

    @Override // r69
    public final void a(pj0 pj0Var, List list) {
        bm.f3(new of((Object) pj0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 10));
    }

    @Override // uv2
    public final void accept(Object obj) {
        jq jqVar = (jq) this.d;
        ((r57) obj).O(jqVar.b, (n57) jqVar.c, (eg6) this.b, (cz6) this.e, this.c);
    }

    @Override // kj0
    public final void b(pj0 pj0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        glc glcVar = (glc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xw8 xw8Var = (xw8) it.next();
            uw8 a = xw8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(xw8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        bm.f3(new oo0(chat, this.c, arrayList, glcVar, (byte) 0));
    }

    @Override // fo
    public final void c(CharSequence charSequence) {
        ho hoVar = (ho) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = hoVar.j(this.c - ((int) Math.ceil(Math.min(hoVar.d, hoVar.j))), charSequence);
        eo eoVar = new eo(hoVar, j, hoVar.d, arrayList.size());
        eo eoVar2 = new eo(hoVar, j, hoVar.j, arrayList2.size());
        arrayList2.add(eoVar);
        arrayList.add(eoVar2);
        float f = hoVar.d;
        float f2 = eoVar.f;
        hoVar.d = f + f2;
        hoVar.j += f2;
        hoVar.f(eoVar);
        hoVar.g(eoVar2);
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        m4a m4aVar = (m4a) this.d;
        e eVar = (e) this.b;
        iwb iwbVar = (iwb) this.e;
        ArrayList arrayList = m4aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (njc.h(i2).p()) {
                if (!njc.h(i2).p()) {
                    new ys8(eVar, 24, true).show();
                    return true;
                }
                k4a k4aVar = ((l4a) view).a;
                if (k4aVar != null) {
                    k4aVar.p();
                }
                j4a j4aVar = (j4a) arrayList.get(i);
                wz5 K = wz5.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, kh6.M0(TextUtils.isEmpty(j4aVar.c) ? 2131745545 : 2131745533, null), new r96((Object) m4aVar, i2, (Object) j4aVar, (Object) iwbVar, (byte) 27), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // lt5
    public final boolean e() {
        return true;
    }

    @Override // dl7
    public final void g(boolean z) {
        bm3 bm3Var = (bm3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView v3 = bm3Var.v3();
        int i = this.c;
        if (v3 != null) {
            v3.n(arrayList2, i == 102 ? 27 : 26, null, null, new jj3(bm3Var, i, arrayList2, z, hashSet), null);
        }
        bm3Var.z3(i == 103);
    }

    @Override // lt5
    public final el8 getCloseIntoObject() {
        return null;
    }

    @Override // lt5
    public final String getInitialSearchString() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd
    public final void m(de deVar, int i) {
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
                final xf1 xf1Var = (xf1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                gg1 gg1Var = xf1Var.a;
                long j = gg1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    i2 = ((e) gg1Var).currentAccount;
                    toggleusername3.bot = xi7.s1(i2).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = gg1Var.getConnectionsManager();
                final int i4 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() { // from class: vf1
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        bm.f3(new wf1(xf1.this, str, tLObject, i4, z2, tL_error, tL_username, z));
                    }
                });
                gg1Var.x.add(tL_username.username);
                ((cg1) view).setLoading(true);
                break;
            case 3:
                g43 g43Var = (g43) obj3;
                l61 l61Var = (l61) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(getgroupcallstreamrtmpurl, new e43(g43Var, l61Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                kra kraVar = (kra) obj3;
                pa7 pa7Var = (pa7) obj;
                de[] deVarArr = {new de(3, (iwb) obj2, kraVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) pa7Var.k.media;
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
                tL_messages_editMessage.peer = xi7.s1(i5).j1(kraVar.m1);
                tL_messages_editMessage.id = pa7Var.f1();
                tL_messages_editMessage.flags |= TLObject.FLAG_14;
                bm.g3(new doa(deVarArr, i5, ConnectionsManager.getInstance(i5).sendRequest(tL_messages_editMessage, new fi((Object) kraVar, (Object) deVarArr, i5, (Object) tL_messages_editMessage, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).c0((TL_account.Passkey) obj2, (String) obj, i3);
                break;
        }
    }

    @Override // lt5
    public final boolean y() {
        return false;
    }

    public /* synthetic */ zn(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ zn(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public /* synthetic */ zn(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public /* synthetic */ zn(ArrayList arrayList, TLRPC.Chat chat, int i, glc glcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = glcVar;
    }

    @Override // lt5
    public final void J(float f) {
    }

    @Override // lt5
    public final void U() {
    }

    @Override // lt5
    public final void P(boolean z, boolean z2) {
    }
}
