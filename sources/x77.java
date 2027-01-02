// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class x77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ x77(rd7 rd7Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set set;
        byte b = this.a;
        cqc cqcVar = cqc.b;
        rd7 rd7Var = this.b;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                rd7Var.P0 = false;
                ArrayList arrayList = rd7Var.R0;
                arrayList.clear();
                if (tLObject instanceof Vector) {
                    arrayList.addAll(((Vector) tLObject).objects);
                }
                rd7Var.getNotificationCenter().k(jq7.T2, new Object[0]);
                break;
            case 1:
                rd7Var.q2 = false;
                SharedPreferences.Editor edit = rd7Var.c4.edit();
                edit.putBoolean("EnableContactJoined", dja.b(xfb.a, tLObject));
                edit.commit();
                rd7Var.getUserConfig().X = true;
                rd7Var.getUserConfig().u(false);
                break;
            case 2:
                if (tLObject instanceof eed) {
                    rd7Var.k5 = (eed) tLObject;
                    rd7Var.j5 = System.currentTimeMillis();
                }
                rd7Var.h5 = false;
                eed eedVar = rd7Var.k5;
                if (eedVar != null && (set = rd7Var.Q3) != null) {
                    if (eedVar.sensitive_enabled) {
                        set.add("sensitive");
                    } else {
                        set.remove("sensitive");
                    }
                    SharedPreferences sharedPreferences = rd7Var.d4;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", rd7Var.Q3).apply();
                    }
                }
                ArrayList arrayList2 = rd7Var.i5;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        ((xjf) obj).a(rd7Var.k5);
                    }
                    rd7Var.i5.clear();
                    rd7Var.i5 = null;
                }
                rd7Var.getNotificationCenter().k(jq7.Z3, new Object[0]);
                break;
            case 3:
                us usVar = rd7Var.r4;
                if (!rd7Var.getUserConfig().o() && (tLObject instanceof mjd)) {
                    e7c e7cVar = ((mjd) tLObject).config;
                    if (e7cVar instanceof j7c) {
                        SharedPreferences.Editor edit2 = rd7Var.d4.edit();
                        usVar.a(edit2, (j7c) e7cVar);
                        edit2.apply();
                        usVar.b();
                        break;
                    }
                }
                break;
            case 4:
                qkd qkdVar = (qkd) tLObject;
                rd7Var.o4(qkdVar.users, false);
                rd7Var.h4(qkdVar.chats, false);
                ArrayList arrayList3 = rd7Var.s;
                arrayList3.clear();
                arrayList3.addAll(qkdVar.urls);
                rd7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 5:
                rd7Var.p2--;
                if (tLObject instanceof hqc) {
                    hqc hqcVar = (hqc) tLObject;
                    SharedPreferences.Editor edit3 = rd7Var.c4.edit();
                    edit3.putBoolean("EnableReactionsMessages", hqcVar.messages_notify_from != null);
                    cqc cqcVar2 = hqcVar.messages_notify_from;
                    if (cqcVar2 != null) {
                        edit3.putBoolean("EnableReactionsMessagesContacts", cqcVar2 == cqcVar);
                    }
                    edit3.putBoolean("EnableReactionsStories", hqcVar.stories_notify_from != null);
                    cqc cqcVar3 = hqcVar.stories_notify_from;
                    if (cqcVar3 != null) {
                        edit3.putBoolean("EnableReactionsStoriesContacts", cqcVar3 == cqcVar);
                    }
                    edit3.putBoolean("EnableReactionsPreview", hqcVar.show_previews);
                    rd7Var.getNotificationsController().k0.c(hqcVar.sound, edit3, 0L, 0L, 4);
                    edit3.apply();
                }
                if (rd7Var.p2 == 0) {
                    rd7Var.getUserConfig().W = true;
                    rd7Var.getUserConfig().u(false);
                    break;
                }
                break;
            case 6:
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size2 = vector.objects.size();
                    int i2 = 0;
                    while (true) {
                        rd7 rd7Var2 = this.b;
                        if (i2 >= size2) {
                            rd7Var2.getUserConfig().x = true;
                            rd7Var2.getUserConfig().u(false);
                            rd7Var2.getNotificationCenter().k(2, 256);
                            rd7Var2.b2 = false;
                            break;
                        } else {
                            urb urbVar = (urb) vector.objects.get(i2);
                            if (urbVar instanceof vrb) {
                                ylc ylcVar = ((vrb) urbVar).peer;
                                long j = ylcVar.user_id;
                                if (j == 0) {
                                    long j2 = ylcVar.chat_id;
                                    j = j2 != 0 ? -j2 : -ylcVar.channel_id;
                                }
                                long j3 = j;
                                rd7Var2.getMessagesStorage().M1(j3, true);
                                krb krbVar = (krb) rd7Var2.W.f(j3);
                                if (krbVar != null && !krbVar.unread_mark) {
                                    krbVar.unread_mark = true;
                                    if (krbVar.unread_count == 0) {
                                        rd7Var2.t2(j3, 0L, null);
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                }
                break;
            case 7:
                if (tLObject instanceof hqc) {
                    hqc hqcVar2 = (hqc) tLObject;
                    SharedPreferences.Editor edit4 = rd7Var.c4.edit();
                    edit4.putBoolean("EnableReactionsMessages", hqcVar2.messages_notify_from != null);
                    cqc cqcVar4 = hqcVar2.messages_notify_from;
                    if (cqcVar4 != null) {
                        edit4.putBoolean("EnableReactionsMessagesContacts", cqcVar4 == cqcVar);
                    }
                    edit4.putBoolean("EnableReactionsStories", hqcVar2.stories_notify_from != null);
                    cqc cqcVar5 = hqcVar2.stories_notify_from;
                    if (cqcVar5 != null) {
                        edit4.putBoolean("EnableReactionsStoriesContacts", cqcVar5 == cqcVar);
                    }
                    edit4.putBoolean("EnableReactionsPreview", hqcVar2.show_previews);
                    rd7Var.getNotificationsController().k0.c(hqcVar2.sound, edit4, 0L, 0L, 4);
                    edit4.apply();
                    rd7Var.getNotificationCenter().k(45, new Object[0]);
                    break;
                }
                break;
            default:
                rd7Var.d4((k8d) tLObject, false);
                break;
        }
    }
}
