// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class x87 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x87(ux5 ux5Var, long j, boolean z, zce zceVar) {
        this.a = (byte) 2;
        this.d = ux5Var;
        this.c = j;
        this.b = z;
        this.e = zceVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        ArrayList arrayList;
        b9c m9cVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) obj2;
                jlb jlbVar = (jlb) obj;
                jhd jhdVar = (jhd) tLObject;
                if (jhdVar != null) {
                    TLRPC.ChannelParticipant channelParticipant = jhdVar.participant;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantSelf) {
                        TLRPC.TL_channelParticipantSelf tL_channelParticipantSelf = (TLRPC.TL_channelParticipantSelf) channelParticipant;
                        if (jlbVar.megagroup) {
                            hg7 messagesStorage = rd7Var.getMessagesStorage();
                            long j = jlbVar.id;
                            messagesStorage.getClass();
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            boolean[] zArr = new boolean[1];
                            messagesStorage.a.b(new fe7(messagesStorage, j, zArr, countDownLatch, (byte) 0));
                            try {
                                countDownLatch.await();
                            } catch (Exception e) {
                                messagesStorage.p(e, true);
                            }
                            if (zArr[0]) {
                            }
                        }
                        pm.h3(new tz6(rd7Var, jhdVar, (byte) 19));
                        rd7Var.getMessagesStorage().s1(jhdVar.users, jhdVar.chats, true, true);
                        long j2 = this.c;
                        if (z && Math.abs(rd7Var.getConnectionsManager().getCurrentTime() - jhdVar.participant.date) < 86400) {
                            hg7 messagesStorage2 = rd7Var.getMessagesStorage();
                            messagesStorage2.getClass();
                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                            boolean[] zArr2 = new boolean[1];
                            messagesStorage2.a.b(new fe7(messagesStorage2, j2, zArr2, countDownLatch2, (byte) 1));
                            try {
                                countDownLatch2.await();
                            } catch (Exception e2) {
                                messagesStorage2.p(e2, true);
                            }
                            if (!zArr2[0]) {
                                ogc ogcVar = new ogc();
                                ogcVar.flags = 256;
                                int i = rd7Var.getUserConfig().i();
                                ogcVar.id = i;
                                ogcVar.local_id = i;
                                ogcVar.date = jhdVar.participant.date;
                                umc umcVar = new umc();
                                ogcVar.from_id = umcVar;
                                umcVar.user_id = jhdVar.participant.inviter_id;
                                qmc qmcVar = new qmc();
                                ogcVar.peer_id = qmcVar;
                                qmcVar.channel_id = j2;
                                ogcVar.media_unread = true;
                                ogcVar.unread = true;
                                ogcVar.post = true;
                                if (tL_channelParticipantSelf.via_invite && tL_channelParticipantSelf.inviter_id == rd7Var.getUserConfig().e()) {
                                    m9cVar = new x9c();
                                    ogcVar.action = m9cVar;
                                } else {
                                    m9cVar = new m9c();
                                    ogcVar.action = m9cVar;
                                }
                                m9cVar.users.add(Long.valueOf(rd7Var.getUserConfig().e()));
                                ogcVar.dialog_id = -j2;
                                rd7Var.getUserConfig().u(false);
                                arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                for (int i2 = 0; i2 < jhdVar.users.size(); i2++) {
                                    w8d w8dVar = jhdVar.users.get(i2);
                                    concurrentHashMap.put(Long.valueOf(w8dVar.id), w8dVar);
                                }
                                arrayList2.add(ogcVar);
                                arrayList.add(new n57(rd7Var.currentAccount, (a9c) ogcVar, (AbstractMap) concurrentHashMap, (AbstractMap) null, true, false));
                                if (ogcVar.from_id.user_id != rd7Var.getUserConfig().e()) {
                                    rd7Var.getMessagesStorage().a.b(new g87(rd7Var, arrayList, (byte) 2));
                                }
                                rd7Var.getMessagesStorage().p1(arrayList2, true, true, false, 0, false, 0, 0L);
                                ArrayList arrayList3 = arrayList;
                                hg7 messagesStorage3 = rd7Var.getMessagesStorage();
                                messagesStorage3.a.b(new ke7(messagesStorage3, jhdVar.participant.inviter_id, j2, (byte) 1));
                                pm.h3(new qa7((Object) rd7Var, j2, (Object) arrayList3, (Object) jhdVar, (byte) 15));
                                break;
                            }
                        }
                        arrayList = null;
                        ArrayList arrayList32 = arrayList;
                        hg7 messagesStorage32 = rd7Var.getMessagesStorage();
                        messagesStorage32.a.b(new ke7(messagesStorage32, jhdVar.participant.inviter_id, j2, (byte) 1));
                        pm.h3(new qa7((Object) rd7Var, j2, (Object) arrayList32, (Object) jhdVar, (byte) 15));
                    }
                }
                break;
            case 1:
                du0 du0Var = (du0) obj2;
                du0Var.getClass();
                pm.h3(new yt0(du0Var, bvbVar, tLObject, (TwoStepVerificationActivity) obj, this.b, this.c));
                break;
            case 2:
                ux5 ux5Var = (ux5) obj2;
                zce zceVar = (zce) obj;
                if (tLObject instanceof xld) {
                    rd7.w1(ux5Var.a).d4(((xld) tLObject).updates, false);
                } else if (tLObject instanceof yld) {
                    pm.h3(new qx5(ux5Var, (yld) tLObject, this.c, (byte) 1));
                }
                pm.h3(new hi((Object) ux5Var, (Object) bvbVar, this.b, (Object) zceVar, (byte) 22));
                break;
            case 3:
                pm.h3(new yt0((m76) obj2, tLObject, this.c, (String) obj, this.b, bvbVar));
                break;
            default:
                rd7 rd7Var2 = (rd7) obj2;
                w8d w8dVar2 = (w8d) obj;
                if (bvbVar == null) {
                    if (tLObject instanceof k8d) {
                        rd7Var2.d4((k8d) tLObject, false);
                    }
                    if (z && !hif.D(w8dVar2)) {
                        pm.i3(new u77(rd7Var2, this.c, (byte) 14), 1000L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ x87(byte b, long j, fq7 fq7Var, Object obj, boolean z) {
        this.a = b;
        this.d = fq7Var;
        this.e = obj;
        this.b = z;
        this.c = j;
    }

    public /* synthetic */ x87(m76 m76Var, long j, String str, boolean z) {
        this.a = (byte) 3;
        this.d = m76Var;
        this.c = j;
        this.e = str;
        this.b = z;
    }

    public /* synthetic */ x87(rd7 rd7Var, boolean z, w8d w8dVar, long j) {
        this.a = (byte) 4;
        this.d = rd7Var;
        this.b = z;
        this.e = w8dVar;
        this.c = j;
    }
}
