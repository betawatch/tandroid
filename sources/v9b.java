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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v9b {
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
        li7.s1(djc.t0).j4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01be A[LOOP:1: B:70:0x01bc->B:71:0x01be, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final TLRPC.ChatFull chatFull, final cab cabVar, final ce[] ceVarArr, boolean z) {
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant2;
        boolean z2;
        int size;
        String str;
        int i;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        li7.s1(djc.t0).j4(this.a, false, false);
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
                if (j == djc.h(djc.t0).n && (chatParticipant instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant2 = (TLRPC.TL_chatChannelParticipant) chatParticipant;
                }
            }
        }
        j10.s("StatisticOpenProfile", 2131744472, arrayList2, R.drawable.msg_openprofile, arrayList4);
        arrayList3.add(2);
        arrayList2.add(jh6.M0(2131744470, "StatisticSearchUserHistory"));
        arrayList4.add(Integer.valueOf(R.drawable.msg_msgbubble3));
        arrayList3.add(1);
        if (z) {
            if (tL_chatChannelParticipant == null) {
                if (ceVarArr[0] == null) {
                    ce ceVar = new ce(3, null, cabVar.getFragmentView().getContext());
                    ceVarArr[0] = ceVar;
                    ceVar.r(300L);
                }
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = li7.s1(djc.t0).h1(chatFull.id);
                tL_channels_getParticipant.participant = li7.n1(this.a);
                final byte b = 0;
                ConnectionsManager.getInstance(djc.t0).sendRequest(tL_channels_getParticipant, new RequestDelegate(this) { // from class: q9b
                    public final /* synthetic */ v9b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b2 = 0;
                                final v9b v9bVar = this.b;
                                final cab cabVar2 = cabVar;
                                final ce[] ceVarArr2 = ceVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                am.f3(new Runnable() { // from class: s9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.ChatFull chatFull3 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ce[] ceVarArr3 = ceVarArr2;
                                        cab cabVar3 = cabVar2;
                                        v9b v9bVar2 = v9bVar;
                                        switch (b3) {
                                            case 0:
                                                if (!cabVar3.isFinishing() && cabVar3.getFragmentView() != null && ceVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        v9bVar2.c(chatFull3, cabVar3, ceVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = v9bVar2.a.id;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        v9bVar2.c(chatFull3, cabVar3, ceVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!cabVar3.isFinishing() && cabVar3.getFragmentView() != null && ceVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        v9bVar2.c(chatFull3, cabVar3, ceVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = djc.h(djc.t0).n;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        v9bVar2.c(chatFull3, cabVar3, ceVarArr3, true);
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
                                final v9b v9bVar2 = this.b;
                                final cab cabVar3 = cabVar;
                                final ce[] ceVarArr3 = ceVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                am.f3(new Runnable() { // from class: s9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ce[] ceVarArr32 = ceVarArr3;
                                        cab cabVar32 = cabVar3;
                                        v9b v9bVar22 = v9bVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!cabVar32.isFinishing() && cabVar32.getFragmentView() != null && ceVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        v9bVar22.c(chatFull32, cabVar32, ceVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = v9bVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        v9bVar22.c(chatFull32, cabVar32, ceVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!cabVar32.isFinishing() && cabVar32.getFragmentView() != null && ceVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        v9bVar22.c(chatFull32, cabVar32, ceVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = djc.h(djc.t0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        v9bVar22.c(chatFull32, cabVar32, ceVarArr32, true);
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
                if (ceVarArr[0] == null) {
                    ce ceVar2 = new ce(3, null, cabVar.getFragmentView().getContext());
                    ceVarArr[0] = ceVar2;
                    ceVar2.r(300L);
                }
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant2.channel = li7.s1(djc.t0).h1(chatFull.id);
                tL_channels_getParticipant2.participant = li7.s1(djc.t0).j1(djc.h(djc.t0).n);
                final byte b2 = 1;
                ConnectionsManager.getInstance(djc.t0).sendRequest(tL_channels_getParticipant2, new RequestDelegate(this) { // from class: q9b
                    public final /* synthetic */ v9b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b22 = 0;
                                final v9b v9bVar = this.b;
                                final cab cabVar2 = cabVar;
                                final ce[] ceVarArr2 = ceVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                am.f3(new Runnable() { // from class: s9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b22;
                                        TLRPC.ChatFull chatFull32 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ce[] ceVarArr32 = ceVarArr2;
                                        cab cabVar32 = cabVar2;
                                        v9b v9bVar22 = v9bVar;
                                        switch (b32) {
                                            case 0:
                                                if (!cabVar32.isFinishing() && cabVar32.getFragmentView() != null && ceVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        v9bVar22.c(chatFull32, cabVar32, ceVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = v9bVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        v9bVar22.c(chatFull32, cabVar32, ceVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!cabVar32.isFinishing() && cabVar32.getFragmentView() != null && ceVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        v9bVar22.c(chatFull32, cabVar32, ceVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = djc.h(djc.t0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        v9bVar22.c(chatFull32, cabVar32, ceVarArr32, true);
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
                                final v9b v9bVar2 = this.b;
                                final cab cabVar3 = cabVar;
                                final ce[] ceVarArr3 = ceVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                am.f3(new Runnable() { // from class: s9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ce[] ceVarArr32 = ceVarArr3;
                                        cab cabVar32 = cabVar3;
                                        v9b v9bVar22 = v9bVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!cabVar32.isFinishing() && cabVar32.getFragmentView() != null && ceVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        v9bVar22.c(chatFull32, cabVar32, ceVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = v9bVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        v9bVar22.c(chatFull32, cabVar32, ceVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!cabVar32.isFinishing() && cabVar32.getFragmentView() != null && ceVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        v9bVar22.c(chatFull32, cabVar32, ceVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = djc.h(djc.t0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        v9bVar22.c(chatFull32, cabVar32, ceVarArr32, true);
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
        ce ceVar3 = ceVarArr[0];
        if (ceVar3 != null) {
            ceVar3.dismiss();
            ceVarArr[0] = null;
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
                    i = 2131745197;
                } else {
                    str = "EditAdminRights";
                    i = 2131751263;
                }
                arrayList2.add(jh6.M0(i, str));
                arrayList4.add(Integer.valueOf(z2 ? R.drawable.msg_admins : R.drawable.msg_permissions));
                arrayList3.add(0);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cabVar.getParentActivity());
                CharSequence[] charSequenceArr = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
                Typeface typeface = am.a;
                size = arrayList4.size();
                int[] iArr = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr[i3] = ((Integer) arrayList4.get(i3)).intValue();
                }
                final boolean z4 = z2;
                final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = tL_chatChannelParticipant;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: r9b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        ArrayList arrayList5 = arrayList3;
                        int intValue = ((Integer) arrayList5.get(i4)).intValue();
                        v9b v9bVar = v9b.this;
                        TLRPC.ChatFull chatFull2 = chatFull;
                        cab cabVar2 = cabVar;
                        if (intValue != 0) {
                            if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                                v9bVar.b(cabVar2);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatFull2.id);
                            bundle.putLong("search_from_user_id", v9bVar.a.id);
                            cabVar2.presentFragment(new hw1(bundle));
                            return;
                        }
                        boolean[] zArr = new boolean[1];
                        long j2 = v9bVar.a.id;
                        long j3 = chatFull2.id;
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant3;
                        TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                        String str2 = channelParticipant2.rank;
                        boolean z5 = z4;
                        t9b t9bVar = new t9b(v9bVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, cabVar2);
                        t9bVar.Y0 = new u9b(tL_chatChannelParticipant4, z5, zArr);
                        cabVar2.presentFragment(t9bVar);
                    }
                };
                ce ceVar4 = alertDialog$Builder.a;
                ceVar4.Q = charSequenceArr;
                ceVar4.R = iArr;
                ceVar4.N = onClickListener;
                cabVar.showDialog(ceVar4);
            }
        }
        z2 = false;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(cabVar.getParentActivity());
        CharSequence[] charSequenceArr2 = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
        Typeface typeface2 = am.a;
        size = arrayList4.size();
        int[] iArr2 = new int[size];
        while (i3 < size) {
        }
        final boolean z42 = z2;
        final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant32 = tL_chatChannelParticipant;
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: r9b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                ArrayList arrayList5 = arrayList3;
                int intValue = ((Integer) arrayList5.get(i4)).intValue();
                v9b v9bVar = v9b.this;
                TLRPC.ChatFull chatFull2 = chatFull;
                cab cabVar2 = cabVar;
                if (intValue != 0) {
                    if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                        v9bVar.b(cabVar2);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chatFull2.id);
                    bundle.putLong("search_from_user_id", v9bVar.a.id);
                    cabVar2.presentFragment(new hw1(bundle));
                    return;
                }
                boolean[] zArr = new boolean[1];
                long j2 = v9bVar.a.id;
                long j3 = chatFull2.id;
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant32;
                TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                String str2 = channelParticipant2.rank;
                boolean z5 = z42;
                t9b t9bVar = new t9b(v9bVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, cabVar2);
                t9bVar.Y0 = new u9b(tL_chatChannelParticipant4, z5, zArr);
                cabVar2.presentFragment(t9bVar);
            }
        };
        ce ceVar42 = alertDialog$Builder2.a;
        ceVar42.Q = charSequenceArr2;
        ceVar42.R = iArr2;
        ceVar42.N = onClickListener2;
        cabVar.showDialog(ceVar42);
    }
}
