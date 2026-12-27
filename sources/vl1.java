// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vl1(Object obj, Object obj2, boolean z, byte b) {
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
                an.h3(new un7(this.c, (Object) tL_error, (Object) tLObject, this.d, this.b, (byte) 6));
                break;
            case 1:
                an.h3(new fi(this.c, this.b, (Object) tLObject, this.d, (byte) 12));
                break;
            case 2:
                an.h3(new un7(this.c, (Object) tL_error, (Object) tLObject, this.d, this.b, (byte) 8));
                break;
            case 3:
                an.h3(new fi(this.c, (Object) tLObject, this.d, this.b, (byte) 16));
                break;
            case 4:
                an.h3(new fi(this.c, (Object) tLObject, this.d, this.b, (byte) 20));
                break;
            case 5:
                hx6 hx6Var = (hx6) this.c;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) this.d;
                boolean z = this.b;
                if (tL_error == null) {
                    mkc mkcVar = (mkc) tLObject;
                    if (mkcVar.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < mkcVar.invites.size()) {
                            if (mkcVar.invites.get(i).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = mkcVar.invites.remove(i);
                                an.h3(new ww6(hx6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                an.h3(new ww6(hx6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
            case 6:
                an.h3(new fi((c57) this.c, tL_error, tLObject, (String) this.d, this.b));
                break;
            case 7:
                an.h3(new fi(this.c, (Object) tLObject, this.d, this.b, (byte) 26));
                break;
            case 8:
                wp7 wp7Var = (wp7) this.c;
                boolean z2 = this.b;
                uzc uzcVar = (uzc) this.d;
                wp7Var.getClass();
                an.h3(new fi((Object) wp7Var, (Object) tLObject, z2, (Object) uzcVar, (byte) 28));
                break;
            case 9:
                an.h3(new k47(this.c, this.b, this.d, (byte) 2));
                break;
            case 10:
                an.h3(new zo7((ap7) this.c, (int[]) this.d, tLObject, this.b, (byte) 0));
                break;
            case 11:
                an.h3(new zo7((q08) this.c, (String) this.d, tLObject, this.b, (byte) 2));
                break;
            case 12:
                y08 y08Var = (y08) this.c;
                jp1 jp1Var = (jp1) this.d;
                boolean z3 = this.b;
                y08Var.getClass();
                an.h3(new zo7((Object) y08Var, tLObject, (Object) jp1Var, z3, (byte) 4));
                break;
            case 13:
                an.h3(new un7(this.c, (Object) tL_error, this.b, (Object) tLObject, this.d, (byte) 16));
                break;
            case 14:
                pca pcaVar = (pca) this.c;
                String str = (String) this.d;
                boolean z4 = this.b;
                dv6 dv6Var = pcaVar.h;
                ArrayList arrayList = pcaVar.g;
                int i2 = pcaVar.m;
                if (tL_error == null) {
                    hhc hhcVar = (hhc) tLObject;
                    pcaVar.n = str.toLowerCase();
                    wp7.w1(i2).q4(hhcVar.users, false);
                    wp7.w1(i2).j4(hhcVar.chats, false);
                    arrayList.clear();
                    dv6Var.b();
                    arrayList.addAll(hhcVar.participants);
                    long e = aee.h(i2).e();
                    int size = hhcVar.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = hhcVar.participants.get(i);
                        long F1 = hh7.F1(channelParticipant.peer);
                        if (z4 || F1 != e) {
                            dv6Var.k(F1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 15:
                Utilities.d.b(new un7((d3b) this.c, this.b, tLObject, tL_error, (y2b) this.d));
                break;
            default:
                an.h3(new zo7((rmb) this.c, tLObject, this.b, (df) this.d));
                break;
        }
    }

    public /* synthetic */ vl1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
