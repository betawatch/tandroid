// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class w77 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;

    public /* synthetic */ w77(rd7 rd7Var, byte b) {
        this.a = b;
        this.b = rd7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        byte b2 = 16;
        byte b3 = 2;
        byte b4 = 13;
        byte b5 = 3;
        final byte b6 = 1;
        final byte b7 = 0;
        final rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                rd7Var.getClass();
                pm.h3(new x77(rd7Var, tLObject, b5));
                break;
            case 1:
                if (bvbVar == null && (tLObject instanceof bld)) {
                    bld bldVar = (bld) tLObject;
                    rd7Var.b4(bldVar.pts, -1, bldVar.pts_count);
                    break;
                }
                break;
            case 2:
                rd7Var.C2 = false;
                if (tLObject instanceof vkd) {
                    rd7Var.D2 = ((vkd) tLObject).expires;
                } else if (tLObject instanceof ukd) {
                    ukd ukdVar = (ukd) tLObject;
                    rd7Var.D2 = ukdVar.expires;
                    pm.h3(new tz6(rd7Var, ukdVar, b2));
                } else {
                    rd7Var.D2 = rd7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                rd7Var.c4.edit().putInt("nextTosCheckTime", rd7Var.D2).commit();
                break;
            case 3:
                if (bvbVar == null) {
                    bld bldVar2 = (bld) tLObject;
                    rd7Var.b4(bldVar2.pts, -1, bldVar2.pts_count);
                    break;
                }
                break;
            case 4:
                rd7Var.getClass();
                if (bvbVar == null) {
                    rd7Var.d4((k8d) tLObject, false);
                    break;
                }
                break;
            case 5:
                if (bvbVar == null) {
                    w8d b22 = rd7Var.b2(Long.valueOf(rd7Var.getUserConfig().e()));
                    if (b22 == null) {
                        b22 = rd7Var.getUserConfig().f();
                        rd7Var.n4(b22, true, false);
                    } else {
                        rd7Var.getUserConfig().v(b22);
                    }
                    if (b22 != null) {
                        psd psdVar = (psd) tLObject;
                        ArrayList<qnc> arrayList = psdVar.photo.sizes;
                        qnc y = sc4.y(arrayList, 100, false, null, false);
                        qnc y2 = sc4.y(arrayList, 1000, false, null, false);
                        v9d v9dVar = new v9d();
                        b22.photo = v9dVar;
                        v9dVar.photo_id = psdVar.photo.id;
                        if (y != null) {
                            v9dVar.photo_small = y.location;
                        }
                        if (y2 != null) {
                            v9dVar.photo_big = y2.location;
                        }
                        rd7Var.W0(b22.id).f();
                        rd7Var.W0(b22.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(b22);
                        rd7Var.getMessagesStorage().s1(arrayList2, null, false, true);
                        pm.h3(new i87(rd7Var, b4));
                        break;
                    }
                }
                break;
            case 6:
                rd7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i = 0; i < arrayList3.size(); i++) {
                        if (arrayList3.get(i) instanceof w8d) {
                            arrayList4.add((w8d) arrayList3.get(i));
                        }
                    }
                    rd7Var.getMessagesController().o4(arrayList4, false);
                    break;
                }
                break;
            case 7:
                rd7Var.getClass();
                if (tLObject != null) {
                    rd7Var.d4((k8d) tLObject, false);
                    break;
                }
                break;
            case 8:
                if (bvbVar == null) {
                    pm.h3(new x77(rd7Var, tLObject, (byte) 4));
                    break;
                }
                break;
            case 9:
                pm.h3(new x77(rd7Var, tLObject, (byte) 5));
                break;
            case 10:
                rd7Var.getClass();
                if (tLObject != null) {
                    rd7Var.d4((k8d) tLObject, false);
                    break;
                }
                break;
            case 11:
                if (bvbVar == null) {
                    rd7Var.H2 = System.currentTimeMillis();
                    rd7Var.K2 = false;
                    rd7Var.J2 = (byte) 0;
                } else {
                    long j = rd7Var.H2;
                    if (j != 0) {
                        rd7Var.H2 = j + 5000;
                    }
                }
                rd7Var.I2 = 0;
                break;
            case 12:
                if (bvbVar == null) {
                    rd7Var.K2 = true;
                } else {
                    long j2 = rd7Var.H2;
                    if (j2 != 0) {
                        rd7Var.H2 = j2 + 5000;
                    }
                }
                rd7Var.I2 = 0;
                break;
            case 13:
                rd7Var.getClass();
                pm.h3(new x77(rd7Var, tLObject, b7));
                break;
            case 14:
                rd7Var.getClass();
                if (tLObject != null) {
                    rd7Var.d4((k8d) tLObject, false);
                    pm.h3(new i87(rd7Var, (byte) 29));
                    break;
                }
                break;
            case 15:
                if (tLObject != null) {
                    rd7Var.d4((k8d) tLObject, false);
                    pm.h3(new vb7(rd7Var, (byte) 3));
                    break;
                }
                break;
            case 16:
                pm.h3(new x77(rd7Var, tLObject, b6));
                break;
            case 17:
                pm.h3(new x77(rd7Var, tLObject, (byte) 6));
                break;
            case 18:
                rd7Var.getClass();
                if (bvbVar == null) {
                    bld bldVar3 = (bld) tLObject;
                    rd7Var.b4(bldVar3.pts, -1, bldVar3.pts_count);
                    break;
                }
                break;
            case 19:
                rd7Var.getClass();
                if (tLObject != null) {
                    rd7Var.d4((k8d) tLObject, false);
                    pm.h3(new vb7(rd7Var, (byte) 1));
                    break;
                }
                break;
            case 20:
                pm.h3(new x77(rd7Var, tLObject, (byte) 7));
                break;
            case 21:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (b7 < vector.objects.size()) {
                        arrayList5.add((lrb) vector.objects.get(b7));
                        b7++;
                    }
                    hg7 messagesStorage = rd7Var.getMessagesStorage();
                    messagesStorage.a.b(new ka7(messagesStorage, arrayList5, new vb7(rd7Var, (byte) 16), b4));
                    break;
                } else if (tLObject instanceof imd) {
                    imd imdVar = (imd) tLObject;
                    boolean z = rd7Var.s4;
                    boolean z2 = imdVar.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = rd7Var.d4.edit();
                        rd7Var.s4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        pm.h3(new vb7(rd7Var, (byte) 17));
                    }
                    hg7 messagesStorage2 = rd7Var.getMessagesStorage();
                    messagesStorage2.a.b(new ka7(messagesStorage2, imdVar.filters, new vb7(rd7Var, (byte) 18), b4));
                    break;
                } else {
                    pm.h3(new vb7(rd7Var, (byte) 19));
                    break;
                }
            case 22:
                if (tLObject instanceof ikd) {
                    final ikd ikdVar = (ikd) tLObject;
                    pm.h3(new Runnable() { // from class: g97
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b8 = b6;
                            ikd ikdVar2 = ikdVar;
                            rd7 rd7Var2 = rd7Var;
                            switch (b8) {
                                case 0:
                                    rd7Var2.a5 = false;
                                    rd7Var2.L3 = vz0.f(1, ikdVar2);
                                    rd7Var2.d4.edit().putString("profilePeerColors", rd7Var2.L3.toString()).apply();
                                    break;
                                default:
                                    rd7Var2.Z4 = false;
                                    rd7Var2.K3 = vz0.f(0, ikdVar2);
                                    rd7Var2.d4.edit().putString("peerColors", rd7Var2.K3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 23:
                if (tLObject instanceof ikd) {
                    final ikd ikdVar2 = (ikd) tLObject;
                    pm.h3(new Runnable() { // from class: g97
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b8 = b7;
                            ikd ikdVar22 = ikdVar2;
                            rd7 rd7Var2 = rd7Var;
                            switch (b8) {
                                case 0:
                                    rd7Var2.a5 = false;
                                    rd7Var2.L3 = vz0.f(1, ikdVar22);
                                    rd7Var2.d4.edit().putString("profilePeerColors", rd7Var2.L3.toString()).apply();
                                    break;
                                default:
                                    rd7Var2.Z4 = false;
                                    rd7Var2.K3 = vz0.f(0, ikdVar22);
                                    rd7Var2.d4.edit().putString("peerColors", rd7Var2.K3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 24:
                rd7Var.f2 = false;
                if (bvbVar == null) {
                    eud eudVar = (eud) tLObject;
                    rd7Var.getMessagesStorage().O1(eudVar.date);
                    rd7Var.getMessagesStorage().P1(eudVar.pts);
                    rd7Var.getMessagesStorage().R1(eudVar.seq);
                    rd7Var.getMessagesStorage().Q1(eudVar.qts);
                    for (int i2 = 0; i2 < 3; i2++) {
                        rd7Var.e4(i2, 2);
                    }
                    hg7 messagesStorage3 = rd7Var.getMessagesStorage();
                    hg7 messagesStorage4 = rd7Var.getMessagesStorage();
                    messagesStorage4.K();
                    int i3 = messagesStorage4.w;
                    hg7 messagesStorage5 = rd7Var.getMessagesStorage();
                    messagesStorage5.K();
                    int i4 = messagesStorage5.r;
                    hg7 messagesStorage6 = rd7Var.getMessagesStorage();
                    messagesStorage6.K();
                    int i5 = messagesStorage6.n;
                    hg7 messagesStorage7 = rd7Var.getMessagesStorage();
                    messagesStorage7.K();
                    messagesStorage3.G1(i3, i4, i5, messagesStorage7.s);
                    break;
                } else if (bvbVar.code != 401) {
                    rd7Var.f3();
                    break;
                }
                break;
            case 25:
                pm.h3(new x77(rd7Var, tLObject, b3));
                break;
            case 26:
                rd7 rd7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = rd7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = rd7Var2.U;
                if (tLObject != null) {
                    dod dodVar = (dod) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    for (int i6 = 0; i6 < dodVar.dialogs.size(); i6++) {
                        krb krbVar = dodVar.dialogs.get(i6);
                        pth.w(krbVar);
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(krbVar.id));
                        if (num == null) {
                            num = 0;
                        }
                        concurrentHashMap2.put(Long.valueOf(krbVar.id), Integer.valueOf(Math.max(krbVar.read_inbox_max_id, num.intValue())));
                        if (num.intValue() == 0) {
                            if (krbVar.peer.channel_id != 0) {
                                l6d l6dVar = new l6d();
                                l6dVar.channel_id = krbVar.peer.channel_id;
                                l6dVar.max_id = krbVar.read_inbox_max_id;
                                l6dVar.still_unread_count = krbVar.unread_count;
                                arrayList6.add(l6dVar);
                            } else {
                                q6d q6dVar = new q6d();
                                q6dVar.peer = krbVar.peer;
                                q6dVar.max_id = krbVar.read_inbox_max_id;
                                arrayList6.add(q6dVar);
                            }
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(krbVar.id));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        concurrentHashMap.put(Long.valueOf(krbVar.id), Integer.valueOf(Math.max(krbVar.read_outbox_max_id, num2.intValue())));
                        if (krbVar.read_outbox_max_id > num2.intValue()) {
                            if (krbVar.peer.channel_id != 0) {
                                m6d m6dVar = new m6d();
                                m6dVar.channel_id = krbVar.peer.channel_id;
                                m6dVar.max_id = krbVar.read_outbox_max_id;
                                arrayList6.add(m6dVar);
                            } else {
                                r6d r6dVar = new r6d();
                                r6dVar.peer = krbVar.peer;
                                r6dVar.max_id = krbVar.read_outbox_max_id;
                                arrayList6.add(r6dVar);
                            }
                        }
                    }
                    if (!arrayList6.isEmpty()) {
                        rd7Var2.c4(arrayList6, null, null, false, 0);
                        break;
                    }
                }
                break;
            default:
                pm.h3(new vb7(rd7Var, (byte) 20));
                break;
        }
    }
}
