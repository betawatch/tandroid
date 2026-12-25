// default package

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_translateRichMessage;
import org.telegram.tlgen.TLMethod_messages_translateText;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class wxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wxa(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        yoc yocVar = (yoc) this.c;
        long j = this.b;
        toc tocVar = (toc) this.d;
        synchronized (yocVar) {
            ArrayList arrayList = (ArrayList) yocVar.M.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(tocVar);
                if (arrayList.isEmpty()) {
                    yocVar.M.remove(Long.valueOf(j));
                }
            }
        }
        TLMethod_messages_translateRichMessage tLMethod_messages_translateRichMessage = new TLMethod_messages_translateRichMessage();
        tLMethod_messages_translateRichMessage.flags |= 1;
        tLMethod_messages_translateRichMessage.peer = yocVar.getMessagesController().n1(j);
        tLMethod_messages_translateRichMessage.id = tocVar.b;
        tLMethod_messages_translateRichMessage.to_lang = yoc.E(tocVar.d);
        int sendRequest = yocVar.getConnectionsManager().sendRequest(tLMethod_messages_translateRichMessage, new rl7((Object) yocVar, (Object) tocVar, j, (byte) 21));
        synchronized (yocVar) {
            tocVar.f = sendRequest;
        }
    }

    private final void b() {
        yoc yocVar = (yoc) this.c;
        long j = this.b;
        soc socVar = (soc) this.d;
        synchronized (yocVar) {
            ArrayList arrayList = (ArrayList) yocVar.I.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(socVar);
                if (arrayList.isEmpty()) {
                    yocVar.I.remove(Long.valueOf(j));
                }
            }
        }
        TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
        tLMethod_messages_translateText.flags |= 2;
        ArrayList arrayList2 = socVar.c;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            voc vocVar = (voc) pair.first;
            voc vocVar2 = (voc) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = vocVar.a;
            if (tL_textWithEntities != null && (vocVar2 == null || vocVar2.a == null)) {
                tLMethod_messages_translateText.text.add(tL_textWithEntities);
            }
            if (vocVar.b.size() != (vocVar2 == null ? 0 : vocVar2.b.size())) {
                ArrayList arrayList3 = vocVar.b;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tLMethod_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = vocVar.c;
            if (tL_textWithEntities2 != null && (vocVar2 == null || vocVar2.c == null)) {
                tLMethod_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tLMethod_messages_translateText.to_lang = yoc.E(socVar.e);
        int sendRequest = yocVar.getConnectionsManager().sendRequest(tLMethod_messages_translateText, new rl7((Object) yocVar, (Object) socVar, j, (byte) 20));
        synchronized (yocVar) {
            socVar.h = sendRequest;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((a1b) this.c).k1.presentFragment(wx1.na(((qh7) this.d).i1(), this.b));
                return;
            case 1:
                ndb ndbVar = (ndb) this.c;
                j31 j31Var = (j31) this.d;
                long j = this.b;
                j31Var.c(false);
                ndbVar.z2((int) j, ndbVar.getContext(), true);
                return;
            case 2:
                ndb ndbVar2 = (ndb) this.c;
                long j2 = this.b;
                Runnable runnable = (Runnable) this.d;
                ndbVar2.z2((int) j2, ndbVar2.getContext(), true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                h01[] h01VarArr = (h01[]) this.c;
                long j3 = this.b;
                TL_stories.Boost boost = (TL_stories.Boost) this.d;
                h01 h01Var = h01VarArr[0];
                if (h01Var != null) {
                    h01Var.dismiss();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(wx1.na(boost.giveaway_msg_id, j3));
                    return;
                }
                return;
            case 4:
                ((jlb) this.c).L1((TLRPC.TL_messages_emojiGroups) this.d, this.b);
                return;
            case 5:
                uob uobVar = (uob) this.c;
                long j4 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = uobVar.a;
                uobVar.C.remove(Long.valueOf(j4));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    cq7.w1(i).p4(tL_stories_peerStories.users, false);
                    TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j4));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    uobVar.i.k(im3.n(peerStories.peer), peerStories);
                    if (b2 != null && (uobVar.N(b2) || b2.self)) {
                        uobVar.f(peerStories);
                        gpb gpbVar = uobVar.k;
                        gpbVar.b.a.b(new fpb(gpbVar, peerStories, b));
                    }
                    StringBuilder o = k09.o(j4, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    rk4.b(o.toString());
                    v28.f(i).k(v28.E5, new Object[0]);
                    return;
                }
                return;
            case 6:
                tob tobVar = (tob) this.c;
                long j5 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                uob uobVar2 = tobVar.Q;
                vx3 vx3Var = uobVar2.w;
                tobVar.d = true;
                crb crbVar = tobVar.c;
                if (crbVar.w) {
                    vx3Var.b(crbVar);
                }
                crbVar.w = false;
                crbVar.x = null;
                if (!crbVar.b0) {
                    ArrayList arrayList = vx3Var.b;
                    if (!crbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            crb crbVar2 = (crb) obj;
                            if (crbVar2.g && crbVar2.f == storyItem.id) {
                                arrayList2.add(crbVar2);
                            }
                        }
                        vx3Var.c(arrayList2);
                        vx3Var.e(crbVar);
                        crbVar.b = Utilities.b.nextLong();
                        ux3 ux3Var = new ux3(crbVar);
                        crbVar.g = true;
                        ux3Var.G = true;
                        crbVar.e = j5;
                        ux3Var.I = j5;
                        int i3 = storyItem.id;
                        crbVar.f = i3;
                        ux3Var.H = i3;
                        long j6 = storyItem.expire_date * 1000;
                        crbVar.J = j6;
                        ux3Var.L = j6;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j7 = document.id;
                            crbVar.H = j7;
                            ux3Var.J = j7;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j8 = photo.id;
                                crbVar.I = j8;
                                ux3Var.K = j8;
                            }
                        }
                        arrayList.remove(crbVar);
                        arrayList.add(0, crbVar);
                        vx3Var.a(ux3Var);
                    }
                }
                if (tobVar.b) {
                    return;
                }
                uobVar2.R = false;
                uobVar2.S = null;
                return;
            case 7:
                ((gpb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 8:
                gpb gpbVar2 = (gpb) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                long j9 = this.b;
                qs7 qs7Var = gpbVar2.b;
                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j9 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    qs7Var.p(th, true);
                    return;
                }
            case 9:
                kpb kpbVar = (kpb) this.c;
                View view = (View) this.d;
                long j10 = this.b;
                view.invalidate();
                cq7.w1(kpbVar.a).S1().g0(j10, false);
                return;
            case 10:
                ((ssb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 11:
                gic gicVar = (gic) this.c;
                long j11 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                gicVar.c.put(j11, 0);
                if ((gicVar.m(j11) != null ? r4.size() : 0L) >= tL_messages_savedDialogsNotModified.count) {
                    gicVar.d.put(j11, 1);
                    gicVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j11, true).apply();
                }
                gicVar.getNotificationCenter().k(v28.z5, Long.valueOf(j11), Boolean.FALSE);
                return;
            case 12:
                gic gicVar2 = (gic) this.c;
                long j12 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                gicVar2.n.delete(j12);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    gicVar2.f.k(j12, arrayList4);
                    gicVar2.h.put(j12, System.currentTimeMillis());
                    gicVar2.getNotificationCenter().k(v28.z5, Long.valueOf(j12), Boolean.FALSE);
                    return;
                }
                return;
            case 13:
                gic gicVar3 = (gic) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j13 = this.b;
                jv6 jv6Var = gicVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    jv6 jv6Var2 = (jv6) gicVar3.b.f(j13);
                    if (jv6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) jv6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            jv6Var.l(gic.q(tL_forumTopic2.top_message, j13));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            jv6Var.k(gic.q(i5, j13), tL_forumTopic2);
                            z = true;
                        } else if (tL_forumTopic.top_message == -1 || tL_forumTopic.topMessage == null) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(tL_forumTopic);
                        }
                    }
                }
                if (z) {
                    gicVar3.z(j13, true);
                }
                if (arrayList6 != null) {
                    gicVar3.w(j13, arrayList6, null);
                    return;
                }
                return;
            case 14:
                a();
                return;
            case 15:
                b();
                return;
            case 16:
                ((VideoCapturerDevice) this.c).lambda$init$5(this.b, (String) this.d);
                return;
            case 17:
                ((VideoCapturerDevice) this.c).lambda$init$2(this.b, (Point) this.d);
                return;
            case 18:
                ((VideoFramesRewinder) this.c).lambda$new$1((ArrayList) this.d, this.b);
                return;
            case 19:
                t7b t7bVar = (t7b) this.c;
                Object obj2 = this.d;
                long j14 = this.b;
                m1d m1dVar = (m1d) t7bVar.c;
                String str = swc.a;
                yd4 yd4Var = ((sd4) m1dVar).a;
                lf3 lf3Var = yd4Var.s;
                pl U = lf3Var.U();
                lf3Var.V(U, 26, new jb2(U, obj2, j14));
                if (yd4Var.T == obj2) {
                    yd4Var.m.e(26, new fv3((byte) 24));
                    return;
                }
                return;
            default:
                fld fldVar = (fld) this.c;
                eld eldVar = (eld) this.d;
                long j15 = this.b;
                if (((eld) fldVar.c) == eldVar) {
                    cld cldVar = (cld) fldVar.e;
                    if (cldVar != null) {
                        cn.r(cldVar);
                        fldVar.e = null;
                    }
                    synchronized (kld.y) {
                        kld kldVar = kld.A;
                        if (kldVar != null) {
                            kldVar.q();
                            kld.A = null;
                        }
                    }
                    fldVar.c = null;
                    eldVar.c.run(j15);
                    fldVar.o();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ wxa(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
