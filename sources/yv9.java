// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yv9 extends la {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public yv9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // aa9
    public final int b() {
        return this.d.s.size();
    }

    @Override // aa9
    public final int d(int i) {
        return ((zv9) this.d.s.get(i)).a;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        String str;
        View view = xa9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((zv9) arrayList.get(i)).a == 1) {
            ((tnb) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((zv9) arrayList.get(i)).a == 6) {
            xnb xnbVar = (xnb) view;
            cw9 c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                xnbVar.f(nd6.M0(2131745616, null), c0.a, true);
                int i2 = brb.ck;
                xnbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.b0(xnbVar, i2);
                return;
            }
            xnbVar.f(nd6.M0(2131745609, null), c0.b, false);
            int i3 = brb.Zj;
            xnbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.b0(xnbVar, i3);
            return;
        }
        if (((zv9) arrayList.get(i)).a == 7) {
            job jobVar = (job) view;
            if (i != saveToGallerySettingsActivity.h) {
                jobVar.setText(((zv9) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.c0().c;
            if (saveToGallerySettingsActivity.c != null) {
                jobVar.setText(nd6.a0("SaveToGalleryVideoHintCurrent", null, 2131745612, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                jobVar.setText(nd6.a0("SaveToGalleryVideoHintUser", null, 2131745610, new Object[0]));
                return;
            } else if (i4 == 4) {
                jobVar.setText(nd6.a0("SaveToGalleryVideoHintChannels", null, 2131745613, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    jobVar.setText(nd6.a0("SaveToGalleryVideoHintGroup", null, 2131745611, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((zv9) arrayList.get(i)).a == 5) {
            ((fh5) view).setText(((zv9) arrayList.get(i)).d);
            return;
        }
        if (((zv9) arrayList.get(i)).a == 2) {
            xdc xdcVar = (xdc) view;
            bw9 bw9Var = ((zv9) arrayList.get(i)).c;
            TLObject c2 = saveToGallerySettingsActivity.getMessagesController().c2(bw9Var.d);
            if (c2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) c2;
                str = user.self ? nd6.M0(2131745597, null) : rw2.m(0, user.first_name, user.last_name);
            } else {
                str = c2 instanceof TLRPC.Chat ? ((TLRPC.Chat) c2).title : null;
            }
            xdcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (bw9Var.a()) {
                if (bw9Var.a) {
                    sb.append(nd6.M0(2131745616, null));
                }
                if (bw9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = bw9Var.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(nd6.a0("SaveToGalleryVideos", null, 2131745609, new Object[0]));
                    } else {
                        sb.append(nd6.a0("SaveToGalleryVideosUpTo", null, 2131745608, hm.i0(j2, true, false)));
                    }
                }
            } else {
                sb.append(nd6.M0(2131745617, null));
            }
            xdcVar.d(c2, str, sb, i == arrayList.size() - 1 || ((zv9) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject N0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                tnb tnbVar = new tnb(viewGroup.getContext());
                tnbVar.o(R.drawable.msg_contact_add, nd6.M0(2131747618, null), true);
                tnbVar.g(brb.v6, brb.u6);
                asb.h(brb.d6, null, tnbVar);
                view3 = tnbVar;
                break;
            case 2:
                View xdcVar = new xdc(4, 0, null, viewGroup.getContext(), false, false);
                asb.h(brb.d6, null, xdcVar);
                view = xdcVar;
                view3 = view;
                break;
            case 3:
                view2 = new kfa(viewGroup.getContext(), (mk9) null);
                view3 = view2;
                break;
            case 4:
                tnb tnbVar2 = new tnb(viewGroup.getContext());
                tnbVar2.k(nd6.M0(2131747610, null), false);
                tnbVar2.g(-1, brb.p7);
                asb.h(brb.d6, null, tnbVar2);
                view2 = tnbVar2;
                view3 = view2;
                break;
            case 5:
                View fh5Var = new fh5(viewGroup.getContext());
                asb.h(brb.d6, null, fh5Var);
                view2 = fh5Var;
                view3 = view2;
                break;
            case 6:
                View xnbVar = new xnb(viewGroup.getContext());
                asb.h(brb.d6, null, xnbVar);
                view2 = xnbVar;
                view3 = view2;
                break;
            case 7:
                view3 = new job(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                n1a n1aVar = new n1a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                aw9 aw9Var = new aw9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                aw9Var.setTextSize(hm.L(13.0f));
                aw9Var.setText(hm.i0(524288L, true, false));
                frameLayout.addView(aw9Var, dve.e(-2, -2, 83));
                aw9 aw9Var2 = new aw9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                aw9Var2.setTextSize(hm.L(13.0f));
                frameLayout.addView(aw9Var2, dve.e(-2, -2, 81));
                aw9 aw9Var3 = new aw9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                aw9Var3.setTextSize(hm.L(13.0f));
                aw9Var3.setText(hm.i0(4194304000L, true, false));
                frameLayout.addView(aw9Var3, dve.e(-2, -2, 85));
                linearLayout.addView(frameLayout, dve.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(n1aVar, dve.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                n1aVar.setReportChanges(true);
                n1aVar.setDelegate(new hn2(this, n1aVar, aw9Var, aw9Var2, aw9Var3));
                n1aVar.setProgress(((float) j) > 7.340032E7f ? b10.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                n1aVar.y.o(false, n1aVar.getProgress());
                asb.h(brb.d6, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                wdc wdcVar = new wdc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (fh3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    N0 = ye7.t1(i3).Y1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    N0 = ye7.t1(i2).N0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                wdcVar.a(null, N0);
                asb.h(brb.d6, saveToGallerySettingsActivity.getResourceProvider(), wdcVar);
                view2 = wdcVar;
                view3 = view2;
                break;
            case 10:
                view2 = new kfa(viewGroup.getContext(), (mk9) null);
                view3 = view2;
                break;
        }
        return ow6.h(view3, view3, -1, -2);
    }
}
