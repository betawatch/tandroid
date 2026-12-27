// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wl1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i = 0;
        switch (this.a) {
            case 0:
                an.h3(new io7(this.c, (Object) tL_error, (Object) tLObject, this.d, this.b, (byte) 6));
                break;
            case 1:
                an.h3(new fi(this.c, this.b, (Object) tLObject, this.d, (byte) 12));
                break;
            case 2:
                an.h3(new io7(this.c, (Object) tL_error, (Object) tLObject, this.d, this.b, (byte) 8));
                break;
            case 3:
                an.h3(new fi(this.c, (Object) tLObject, this.d, this.b, (byte) 16));
                break;
            case 4:
                an.h3(new fi(this.c, (Object) tLObject, this.d, this.b, (byte) 20));
                break;
            case 5:
                jx6 jx6Var = (jx6) this.c;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) this.d;
                boolean z = this.b;
                if (tL_error == null) {
                    ulc ulcVar = (ulc) tLObject;
                    if (ulcVar.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < ulcVar.invites.size()) {
                            if (ulcVar.invites.get(i).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = ulcVar.invites.remove(i);
                                an.h3(new yw6(jx6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                an.h3(new yw6(jx6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
            case 6:
                an.h3(new fi((q57) this.c, tL_error, tLObject, (String) this.d, this.b));
                break;
            case 7:
                an.h3(new fi(this.c, (Object) tLObject, this.d, this.b, (byte) 26));
                break;
            case 8:
                kq7 kq7Var = (kq7) this.c;
                boolean z2 = this.b;
                c1d c1dVar = (c1d) this.d;
                kq7Var.getClass();
                an.h3(new fi((Object) kq7Var, (Object) tLObject, z2, (Object) c1dVar, (byte) 28));
                break;
            case 9:
                an.h3(new y47(this.c, this.b, this.d, (byte) 2));
                break;
            case 10:
                an.h3(new np7((op7) this.c, (int[]) this.d, tLObject, this.b, (byte) 0));
                break;
            case 11:
                an.h3(new np7((e18) this.c, (String) this.d, tLObject, this.b, (byte) 2));
                break;
            case 12:
                m18 m18Var = (m18) this.c;
                kp1 kp1Var = (kp1) this.d;
                boolean z3 = this.b;
                m18Var.getClass();
                an.h3(new np7((Object) m18Var, tLObject, (Object) kp1Var, z3, (byte) 4));
                break;
            case 13:
                an.h3(new io7(this.c, (Object) tL_error, this.b, (Object) tLObject, this.d, (byte) 16));
                break;
            case 14:
                oda odaVar = (oda) this.c;
                String str = (String) this.d;
                boolean z4 = this.b;
                fv6 fv6Var = odaVar.h;
                ArrayList arrayList = odaVar.g;
                int i2 = odaVar.m;
                if (tL_error == null) {
                    pic picVar = (pic) tLObject;
                    odaVar.n = str.toLowerCase();
                    kq7.w1(i2).q4(picVar.users, false);
                    kq7.w1(i2).j4(picVar.chats, false);
                    arrayList.clear();
                    fv6Var.b();
                    arrayList.addAll(picVar.participants);
                    long e = mfe.h(i2).e();
                    int size = picVar.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = picVar.participants.get(i);
                        long F1 = vh7.F1(channelParticipant.peer);
                        if (z4 || F1 != e) {
                            fv6Var.k(F1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 15:
                Utilities.d.b(new io7((c4b) this.c, this.b, tLObject, tL_error, (y3b) this.d));
                break;
            default:
                an.h3(new np7((qnb) this.c, tLObject, this.b, (df) this.d));
                break;
        }
    }

    public /* synthetic */ wl1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
