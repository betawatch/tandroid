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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn implements fo, lj0, ud, qk7, sv2, kt5, h69, oe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zn(int i, ju1 ju1Var, iq5 iq5Var, lt5 lt5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = ju1Var;
        this.b = iq5Var;
        this.e = lt5Var;
    }

    @Override // kt5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final ju1 ju1Var = (ju1) this.d;
        final iq5 iq5Var = (iq5) this.b;
        final lt5 lt5Var = (lt5) this.e;
        final int i = this.c;
        am.f3(new Runnable() { // from class: eh8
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
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new nv0(i3, (Object) photoSize2, (Object) photoSize, (Object) ju1Var, (Object) iq5Var, (byte) 9));
                lt5Var.i();
            }
        });
    }

    @Override // h69
    public final void a(qj0 qj0Var, List list) {
        am.f3(new nf((Object) qj0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 10));
    }

    @Override // sv2
    public final void accept(Object obj) {
        jq jqVar = (jq) this.d;
        ((f57) obj).O(jqVar.b, (b57) jqVar.c, (dg6) this.b, (qy6) this.e, this.c);
    }

    @Override // lj0
    public final void b(qj0 qj0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        xkc xkcVar = (xkc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ow8 ow8Var = (ow8) it.next();
            lw8 a = ow8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(ow8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        am.f3(new po0(chat, this.c, arrayList, xkcVar, (byte) 0));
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

    @Override // oe9
    public final boolean d(int i, View view) {
        d4a d4aVar = (d4a) this.d;
        e eVar = (e) this.b;
        ewb ewbVar = (ewb) this.e;
        ArrayList arrayList = d4aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (djc.h(i2).p()) {
                if (!djc.h(i2).p()) {
                    new os8(eVar, 24, true).show();
                    return true;
                }
                b4a b4aVar = ((c4a) view).a;
                if (b4aVar != null) {
                    b4aVar.p();
                }
                a4a a4aVar = (a4a) arrayList.get(i);
                uz5 K = uz5.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, jh6.M0(TextUtils.isEmpty(a4aVar.c) ? 2131745537 : 2131745525, null), new p96((Object) d4aVar, i2, (Object) a4aVar, (Object) ewbVar, (byte) 28), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // kt5
    public final boolean e() {
        return true;
    }

    @Override // qk7
    public final void f(boolean z) {
        am3 am3Var = (am3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView w3 = am3Var.w3();
        int i = this.c;
        if (w3 != null) {
            w3.n(arrayList2, i == 102 ? 27 : 26, null, null, new ij3(am3Var, i, arrayList2, z, hashSet), null);
        }
        am3Var.A3(i == 103);
    }

    @Override // kt5
    public final vk8 getCloseIntoObject() {
        return null;
    }

    @Override // kt5
    public final String getInitialSearchString() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ud
    public final void p(ce ceVar, int i) {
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
                final vf1 vf1Var = (vf1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                eg1 eg1Var = vf1Var.a;
                long j = eg1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    i2 = ((e) eg1Var).currentAccount;
                    toggleusername3.bot = li7.s1(i2).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = eg1Var.getConnectionsManager();
                final int i4 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() { // from class: tf1
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        am.f3(new uf1(vf1.this, str, tLObject, i4, z2, tL_error, tL_username, z));
                    }
                });
                eg1Var.x.add(tL_username.username);
                ((ag1) view).setLoading(true);
                break;
            case 3:
                e43 e43Var = (e43) obj3;
                l61 l61Var = (l61) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(getgroupcallstreamrtmpurl, new c43(e43Var, l61Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                era eraVar = (era) obj3;
                ca7 ca7Var = (ca7) obj;
                ce[] ceVarArr = {new ce(3, (ewb) obj2, eraVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) ca7Var.k.media;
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
                tL_messages_editMessage.peer = li7.s1(i5).j1(eraVar.m1);
                tL_messages_editMessage.id = ca7Var.f1();
                tL_messages_editMessage.flags |= TLObject.FLAG_14;
                am.g3(new xna(ceVarArr, i5, ConnectionsManager.getInstance(i5).sendRequest(tL_messages_editMessage, new ei((Object) eraVar, (Object) ceVarArr, i5, (Object) tL_messages_editMessage, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).d0((TL_account.Passkey) obj2, (String) obj, i3);
                break;
        }
    }

    @Override // kt5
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

    public /* synthetic */ zn(ArrayList arrayList, TLRPC.Chat chat, int i, xkc xkcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = xkcVar;
    }

    @Override // kt5
    public final void J(float f) {
    }

    @Override // kt5
    public final void U() {
    }

    @Override // kt5
    public final void P(boolean z, boolean z2) {
    }
}
