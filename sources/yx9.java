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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yx9 extends ka {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public yx9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // bc9
    public final int b() {
        return this.d.s.size();
    }

    @Override // bc9
    public final int d(int i) {
        return ((zx9) this.d.s.get(i)).a;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        String str;
        View view = yc9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((zx9) arrayList.get(i)).a == 1) {
            ((vpb) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((zx9) arrayList.get(i)).a == 6) {
            zpb zpbVar = (zpb) view;
            cy9 b0 = saveToGallerySettingsActivity.b0();
            if (i == saveToGallerySettingsActivity.e) {
                zpbVar.f(ve6.M0(2131745640, null), b0.a, true);
                int i2 = ctb.ck;
                zpbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.a0(zpbVar, i2);
                return;
            }
            zpbVar.f(ve6.M0(2131745633, null), b0.b, false);
            int i3 = ctb.Zj;
            zpbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.a0(zpbVar, i3);
            return;
        }
        if (((zx9) arrayList.get(i)).a == 7) {
            lqb lqbVar = (lqb) view;
            if (i != saveToGallerySettingsActivity.h) {
                lqbVar.setText(((zx9) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.b0().c;
            if (saveToGallerySettingsActivity.c != null) {
                lqbVar.setText(ve6.a0("SaveToGalleryVideoHintCurrent", null, 2131745636, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                lqbVar.setText(ve6.a0("SaveToGalleryVideoHintUser", null, 2131745634, new Object[0]));
                return;
            } else if (i4 == 4) {
                lqbVar.setText(ve6.a0("SaveToGalleryVideoHintChannels", null, 2131745637, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    lqbVar.setText(ve6.a0("SaveToGalleryVideoHintGroup", null, 2131745635, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((zx9) arrayList.get(i)).a == 5) {
            ((mi5) view).setText(((zx9) arrayList.get(i)).d);
            return;
        }
        if (((zx9) arrayList.get(i)).a == 2) {
            yfc yfcVar = (yfc) view;
            by9 by9Var = ((zx9) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(by9Var.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? ve6.M0(2131745621, null) : pw2.m(0, user.first_name, user.last_name);
            } else {
                str = b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : null;
            }
            yfcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (by9Var.a()) {
                if (by9Var.a) {
                    sb.append(ve6.M0(2131745640, null));
                }
                if (by9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = by9Var.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(ve6.a0("SaveToGalleryVideos", null, 2131745633, new Object[0]));
                    } else {
                        sb.append(ve6.a0("SaveToGalleryVideosUpTo", null, 2131745632, gl.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(ve6.M0(2131745641, null));
            }
            yfcVar.d(b2, str, sb, i == arrayList.size() - 1 || ((zx9) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject M0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                vpb vpbVar = new vpb(viewGroup.getContext());
                vpbVar.o(R.drawable.msg_contact_add, ve6.M0(2131747642, null), true);
                vpbVar.g(ctb.v6, ctb.u6);
                aub.h(ctb.d6, null, vpbVar);
                view3 = vpbVar;
                break;
            case 2:
                View yfcVar = new yfc(4, 0, null, viewGroup.getContext(), false, false);
                aub.h(ctb.d6, null, yfcVar);
                view = yfcVar;
                view3 = view;
                break;
            case 3:
                view2 = new oha(viewGroup.getContext(), (mm9) null);
                view3 = view2;
                break;
            case 4:
                vpb vpbVar2 = new vpb(viewGroup.getContext());
                vpbVar2.k(ve6.M0(2131747634, null), false);
                vpbVar2.g(-1, ctb.p7);
                aub.h(ctb.d6, null, vpbVar2);
                view2 = vpbVar2;
                view3 = view2;
                break;
            case 5:
                View mi5Var = new mi5(viewGroup.getContext());
                aub.h(ctb.d6, null, mi5Var);
                view2 = mi5Var;
                view3 = view2;
                break;
            case 6:
                View zpbVar = new zpb(viewGroup.getContext());
                aub.h(ctb.d6, null, zpbVar);
                view2 = zpbVar;
                view3 = view2;
                break;
            case 7:
                view3 = new lqb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                o3a o3aVar = new o3a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                ay9 ay9Var = new ay9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                ay9Var.setTextSize(gl.M(13.0f));
                ay9Var.setText(gl.j0(524288L, true, false));
                frameLayout.addView(ay9Var, uxe.e(-2, -2, 83));
                ay9 ay9Var2 = new ay9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                ay9Var2.setTextSize(gl.M(13.0f));
                frameLayout.addView(ay9Var2, uxe.e(-2, -2, 81));
                ay9 ay9Var3 = new ay9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                ay9Var3.setTextSize(gl.M(13.0f));
                ay9Var3.setText(gl.j0(4194304000L, true, false));
                frameLayout.addView(ay9Var3, uxe.e(-2, -2, 85));
                linearLayout.addView(frameLayout, uxe.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(o3aVar, uxe.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.b0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                o3aVar.setReportChanges(true);
                o3aVar.setDelegate(new dn2(this, o3aVar, ay9Var, ay9Var2, ay9Var3));
                o3aVar.setProgress(((float) j) > 7.340032E7f ? m00.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                o3aVar.y.n(false, o3aVar.getProgress());
                aub.h(ctb.d6, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                xfc xfcVar = new xfc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (bh3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = fg7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = fg7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                xfcVar.a(null, M0);
                aub.h(ctb.d6, saveToGallerySettingsActivity.getResourceProvider(), xfcVar);
                view2 = xfcVar;
                view3 = view2;
                break;
            case 10:
                view2 = new oha(viewGroup.getContext(), (mm9) null);
                view3 = view2;
                break;
        }
        return sw6.h(view3, view3, -1, -2);
    }
}
