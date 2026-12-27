// default package

import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zjb {
    public TLRPC.User a;
    public String b;

    public static TLRPC.User a(ArrayList arrayList, long j) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user.id == j) {
                return user;
            }
        }
        return null;
    }

    public final void b(e eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a.id);
        wp7.w1(aee.w0).p4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01be A[LOOP:1: B:70:0x01bc->B:71:0x01be, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final TLRPC.ChatFull chatFull, final fkb fkbVar, final df[] dfVarArr, boolean z) {
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant2;
        boolean z2;
        int size;
        String str;
        int i;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        wp7.w1(aee.w0).p4(this.a, false, false);
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (!z || (arrayList = chatFull.participants.participants) == null) {
            tL_chatChannelParticipant = null;
            tL_chatChannelParticipant2 = null;
        } else {
            int size2 = arrayList.size();
            tL_chatChannelParticipant = null;
            tL_chatChannelParticipant2 = null;
            for (int i2 = 0; i2 < size2; i2++) {
                TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i2);
                long j = chatParticipant.user_id;
                if (j == this.a.id && (chatParticipant instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant = (TLRPC.TL_chatChannelParticipant) chatParticipant;
                }
                if (j == aee.h(aee.w0).n && (chatParticipant instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant2 = (TLRPC.TL_chatChannelParticipant) chatParticipant;
                }
            }
        }
        w50.t("StatisticOpenProfile", 2131744349, arrayList2, R.drawable.msg_openprofile, arrayList4);
        arrayList3.add(2);
        arrayList2.add(oo6.M0(2131744347, "StatisticSearchUserHistory"));
        arrayList4.add(Integer.valueOf(R.drawable.msg_msgbubble3));
        arrayList3.add(1);
        if (z) {
            if (tL_chatChannelParticipant == null) {
                if (dfVarArr[0] == null) {
                    df dfVar = new df(3, null, fkbVar.getFragmentView().getContext());
                    dfVarArr[0] = dfVar;
                    dfVar.r(300L);
                }
                nxc nxcVar = new nxc();
                nxcVar.channel = wp7.w1(aee.w0).j1(chatFull.id);
                nxcVar.participant = wp7.r1(this.a);
                final byte b = 0;
                ConnectionsManager.getInstance(aee.w0).sendRequest(nxcVar, new RequestDelegate(this) { // from class: ujb
                    public final /* synthetic */ zjb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b2 = 0;
                                final zjb zjbVar = this.b;
                                final fkb fkbVar2 = fkbVar;
                                final df[] dfVarArr2 = dfVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                an.h3(new Runnable() { // from class: wjb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.ChatFull chatFull3 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        df[] dfVarArr3 = dfVarArr2;
                                        fkb fkbVar3 = fkbVar2;
                                        zjb zjbVar2 = zjbVar;
                                        switch (b3) {
                                            case 0:
                                                if (!fkbVar3.isFinishing() && fkbVar3.getFragmentView() != null && dfVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        zjbVar2.c(chatFull3, fkbVar3, dfVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = zjbVar2.a.id;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        zjbVar2.c(chatFull3, fkbVar3, dfVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!fkbVar3.isFinishing() && fkbVar3.getFragmentView() != null && dfVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        zjbVar2.c(chatFull3, fkbVar3, dfVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = aee.h(aee.w0).n;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        zjbVar2.c(chatFull3, fkbVar3, dfVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b3 = 1;
                                final zjb zjbVar2 = this.b;
                                final fkb fkbVar3 = fkbVar;
                                final df[] dfVarArr3 = dfVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                an.h3(new Runnable() { // from class: wjb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        df[] dfVarArr32 = dfVarArr3;
                                        fkb fkbVar32 = fkbVar3;
                                        zjb zjbVar22 = zjbVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!fkbVar32.isFinishing() && fkbVar32.getFragmentView() != null && dfVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        zjbVar22.c(chatFull32, fkbVar32, dfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = zjbVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        zjbVar22.c(chatFull32, fkbVar32, dfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!fkbVar32.isFinishing() && fkbVar32.getFragmentView() != null && dfVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        zjbVar22.c(chatFull32, fkbVar32, dfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = aee.h(aee.w0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        zjbVar22.c(chatFull32, fkbVar32, dfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return;
            }
            if (tL_chatChannelParticipant2 == null) {
                if (dfVarArr[0] == null) {
                    df dfVar2 = new df(3, null, fkbVar.getFragmentView().getContext());
                    dfVarArr[0] = dfVar2;
                    dfVar2.r(300L);
                }
                nxc nxcVar2 = new nxc();
                nxcVar2.channel = wp7.w1(aee.w0).j1(chatFull.id);
                nxcVar2.participant = wp7.w1(aee.w0).n1(aee.h(aee.w0).n);
                final byte b2 = 1;
                ConnectionsManager.getInstance(aee.w0).sendRequest(nxcVar2, new RequestDelegate(this) { // from class: ujb
                    public final /* synthetic */ zjb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b22 = 0;
                                final zjb zjbVar = this.b;
                                final fkb fkbVar2 = fkbVar;
                                final df[] dfVarArr2 = dfVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                an.h3(new Runnable() { // from class: wjb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b22;
                                        TLRPC.ChatFull chatFull32 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        df[] dfVarArr32 = dfVarArr2;
                                        fkb fkbVar32 = fkbVar2;
                                        zjb zjbVar22 = zjbVar;
                                        switch (b32) {
                                            case 0:
                                                if (!fkbVar32.isFinishing() && fkbVar32.getFragmentView() != null && dfVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        zjbVar22.c(chatFull32, fkbVar32, dfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = zjbVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        zjbVar22.c(chatFull32, fkbVar32, dfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!fkbVar32.isFinishing() && fkbVar32.getFragmentView() != null && dfVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        zjbVar22.c(chatFull32, fkbVar32, dfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = aee.h(aee.w0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        zjbVar22.c(chatFull32, fkbVar32, dfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b3 = 1;
                                final zjb zjbVar2 = this.b;
                                final fkb fkbVar3 = fkbVar;
                                final df[] dfVarArr3 = dfVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                an.h3(new Runnable() { // from class: wjb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        df[] dfVarArr32 = dfVarArr3;
                                        fkb fkbVar32 = fkbVar3;
                                        zjb zjbVar22 = zjbVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!fkbVar32.isFinishing() && fkbVar32.getFragmentView() != null && dfVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        zjbVar22.c(chatFull32, fkbVar32, dfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = zjbVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        zjbVar22.c(chatFull32, fkbVar32, dfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!fkbVar32.isFinishing() && fkbVar32.getFragmentView() != null && dfVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        zjbVar22.c(chatFull32, fkbVar32, dfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = aee.h(aee.w0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        zjbVar22.c(chatFull32, fkbVar32, dfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return;
            }
        }
        df dfVar3 = dfVarArr[0];
        if (dfVar3 != null) {
            dfVar3.dismiss();
            dfVarArr[0] = null;
        }
        if (tL_chatChannelParticipant2 != null && tL_chatChannelParticipant != null && tL_chatChannelParticipant2.user_id != tL_chatChannelParticipant.user_id) {
            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = tL_chatChannelParticipant2.channelParticipant.admin_rights;
            boolean z3 = tL_chatAdminRights != null && tL_chatAdminRights.add_admins;
            if (z3 && ((channelParticipant instanceof TLRPC.TL_channelParticipantCreator) || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit))) {
                z3 = false;
            }
            if (z3) {
                z2 = channelParticipant.admin_rights == null;
                if (z2) {
                    str = "SetAsAdmin";
                    i = 2131745103;
                } else {
                    str = "EditAdminRights";
                    i = 2131751227;
                }
                arrayList2.add(oo6.M0(i, str));
                arrayList4.add(Integer.valueOf(z2 ? R.drawable.msg_admins : R.drawable.msg_permissions));
                arrayList3.add(0);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fkbVar.getParentActivity());
                CharSequence[] charSequenceArr = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
                Typeface typeface = an.a;
                size = arrayList4.size();
                int[] iArr = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr[i3] = ((Integer) arrayList4.get(i3)).intValue();
                }
                final boolean z4 = z2;
                final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = tL_chatChannelParticipant;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: vjb
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        ArrayList arrayList5 = arrayList3;
                        int intValue = ((Integer) arrayList5.get(i4)).intValue();
                        zjb zjbVar = zjb.this;
                        TLRPC.ChatFull chatFull2 = chatFull;
                        fkb fkbVar2 = fkbVar;
                        if (intValue != 0) {
                            if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                                zjbVar.b(fkbVar2);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatFull2.id);
                            bundle.putLong("search_from_user_id", zjbVar.a.id);
                            fkbVar2.presentFragment(new qx1(bundle));
                            return;
                        }
                        boolean[] zArr = new boolean[1];
                        long j2 = zjbVar.a.id;
                        long j3 = chatFull2.id;
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant3;
                        TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                        String str2 = channelParticipant2.rank;
                        boolean z5 = z4;
                        xjb xjbVar = new xjb(zjbVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, fkbVar2);
                        xjbVar.b1 = new yjb(tL_chatChannelParticipant4, z5, zArr);
                        fkbVar2.presentFragment(xjbVar);
                    }
                };
                df dfVar4 = alertDialog$Builder.a;
                dfVar4.T = charSequenceArr;
                dfVar4.U = iArr;
                dfVar4.Q = onClickListener;
                fkbVar.showDialog(dfVar4);
            }
        }
        z2 = false;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(fkbVar.getParentActivity());
        CharSequence[] charSequenceArr2 = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
        Typeface typeface2 = an.a;
        size = arrayList4.size();
        int[] iArr2 = new int[size];
        while (i3 < size) {
        }
        final boolean z42 = z2;
        final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant32 = tL_chatChannelParticipant;
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: vjb
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                ArrayList arrayList5 = arrayList3;
                int intValue = ((Integer) arrayList5.get(i4)).intValue();
                zjb zjbVar = zjb.this;
                TLRPC.ChatFull chatFull2 = chatFull;
                fkb fkbVar2 = fkbVar;
                if (intValue != 0) {
                    if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                        zjbVar.b(fkbVar2);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chatFull2.id);
                    bundle.putLong("search_from_user_id", zjbVar.a.id);
                    fkbVar2.presentFragment(new qx1(bundle));
                    return;
                }
                boolean[] zArr = new boolean[1];
                long j2 = zjbVar.a.id;
                long j3 = chatFull2.id;
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant32;
                TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                String str2 = channelParticipant2.rank;
                boolean z5 = z42;
                xjb xjbVar = new xjb(zjbVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, fkbVar2);
                xjbVar.b1 = new yjb(tL_chatChannelParticipant4, z5, zArr);
                fkbVar2.presentFragment(xjbVar);
            }
        };
        df dfVar42 = alertDialog$Builder2.a;
        dfVar42.T = charSequenceArr2;
        dfVar42.U = iArr2;
        dfVar42.Q = onClickListener2;
        fkbVar.showDialog(dfVar42);
    }
}
