// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z39 extends zf9 {
    public final Context c;
    public final /* synthetic */ b49 d;

    public z39(b49 b49Var, Context context) {
        this.d = b49Var;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int b = bh9Var.b();
        b49 b49Var = this.d;
        if (b == b49Var.G) {
            return b49Var.r;
        }
        if (bh9Var.b() == b49Var.Y) {
            return true;
        }
        switch (bh9Var.f) {
        }
        return b49Var.r;
    }

    @Override // fg9
    public final int b() {
        return this.d.a0;
    }

    @Override // fg9
    public final int d(int i) {
        b49 b49Var = this.d;
        if (i == b49Var.x || i == b49Var.M || i == b49Var.V || i == b49Var.R) {
            return 0;
        }
        if (i == b49Var.H || i == b49Var.I || i == b49Var.K || i == b49Var.J || i == b49Var.S || i == b49Var.T || i == b49Var.Y) {
            return 1;
        }
        if (i == b49Var.P || i == b49Var.X || i == b49Var.L || i == b49Var.U) {
            return 2;
        }
        if (i == b49Var.W) {
            return 3;
        }
        if (i == b49Var.N || i == b49Var.O) {
            return 4;
        }
        if (i == b49Var.y) {
            return 5;
        }
        if (i == b49Var.E || i == b49Var.Z) {
            return 6;
        }
        return (i == b49Var.F || i == b49Var.G || i == b49Var.Q) ? 7 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        b49 b49Var = this.d;
        rxb rxbVar = b49Var.e;
        long j = b49Var.h;
        long j2 = b49Var.f;
        int i8 = bh9Var.f;
        View view = bh9Var.a;
        switch (i8) {
            case 0:
                tl5 tl5Var = (tl5) view;
                if (i != b49Var.x) {
                    if (i != b49Var.M) {
                        if (i != b49Var.V) {
                            if (i == b49Var.R) {
                                tl5Var.setText(fi6.M0(2131742833, null));
                                break;
                            }
                        } else {
                            tl5Var.setText(fi6.M0(2131747546, null));
                            break;
                        }
                    } else {
                        tl5Var.setText(fi6.M0(2131746281, null));
                        break;
                    }
                } else {
                    tl5Var.setText(fi6.M0(2131750425, null));
                    break;
                }
                break;
            case 1:
                nwb nwbVar = (nwb) view;
                String p = mx7.p(j2, j, false);
                i2 = ((e) b49Var).currentAccount;
                SharedPreferences sharedPreferences = ij7.s1(i2).Z3;
                if (i != b49Var.Y) {
                    xyb.X(nwbVar.getTextView(), vxb.A6, rxbVar);
                    if (i != b49Var.H) {
                        if (i != b49Var.S) {
                            if (i != b49Var.I) {
                                if (i != b49Var.K) {
                                    if (i != b49Var.J) {
                                        if (i == b49Var.T) {
                                            int g = a37.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            nwbVar.c(fi6.M0(2131743172, null), fi6.M0(2131748441, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        nwbVar.c(fi6.M0(2131743172, null), fi6.M0(2131743170, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    nwbVar.c(fi6.M0(2131743172, null), fi6.M0(2131745000, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                nwbVar.c(fi6.M0(2131743172, null), fi6.M0(2131743171, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = a37.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = a37.g("smart_delay_", p, sharedPreferences, ov7.J2);
                                        if (g2 != 0) {
                                            nwbVar.c(fi6.M0(2131744934, null), fi6.a0("SmartNotificationsInfo", null, 2131744932, Integer.valueOf(g2), fi6.G(g3 / 60, "Minutes", new Object[0])), false, b49Var.K != -1);
                                            break;
                                        } else {
                                            nwbVar.c(fi6.M0(2131744934, null), fi6.M0(2131744933, null), false, b49Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = a37.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        nwbVar.c(fi6.M0(2131747548, null), fi6.M0(2131747523, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    nwbVar.c(fi6.M0(2131747548, null), fi6.M0(2131747524, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                nwbVar.c(fi6.M0(2131747548, null), fi6.M0(2131747522, null), false, false);
                                                break;
                                            }
                                        } else {
                                            nwbVar.c(fi6.M0(2131747548, null), fi6.M0(2131747521, null), false, false);
                                            break;
                                        }
                                    } else {
                                        nwbVar.c(fi6.M0(2131747548, null), fi6.M0(2131747525, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = a37.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = fi6.M0(2131743172, null);
                                                String M03 = fi6.M0(2131748441, null);
                                                if (b49Var.J == -1 && b49Var.K == -1) {
                                                    r11 = false;
                                                }
                                                nwbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = fi6.M0(2131743172, null);
                                            String M05 = fi6.M0(2131743170, null);
                                            if (b49Var.J == -1 && b49Var.K == -1) {
                                                r11 = false;
                                            }
                                            nwbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = fi6.M0(2131743172, null);
                                        String M07 = fi6.M0(2131745000, null);
                                        if (b49Var.J == -1 && b49Var.K == -1) {
                                            r11 = false;
                                        }
                                        nwbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = fi6.M0(2131743172, null);
                                    String M09 = fi6.M0(2131743171, null);
                                    if (b49Var.J == -1 && b49Var.K == -1) {
                                        r11 = false;
                                    }
                                    nwbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(o40.j("ringtone_", p), fi6.M0(2131751558, null));
                            if (string.equals("NoSound")) {
                                string = fi6.M0(2131747797, null);
                            }
                            nwbVar.c(fi6.M0(2131742795, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(o40.j("sound_", p), fi6.M0(2131744914, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = b49Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? fi6.M0(2131751638, null) : ey7.h0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = fi6.M0(2131747797, null);
                        } else if (string2.equals("Default")) {
                            string2 = fi6.M0(2131744914, null);
                        }
                        nwbVar.c(fi6.M0(2131744917, null), string2, false, true);
                        break;
                    }
                } else {
                    nwbVar.b(fi6.M0(2131745743, null), false);
                    xyb.X(nwbVar.getTextView(), vxb.k7, rxbVar);
                    break;
                }
                break;
            case 2:
                fvb fvbVar = (fvb) view;
                fvbVar.setFixedSize(0);
                if (i != b49Var.P) {
                    if (i != b49Var.X) {
                        if (i != b49Var.L) {
                            if (i == b49Var.U) {
                                fvbVar.setText(fi6.M0(2131742798, null));
                                break;
                            }
                        } else if (b49Var.K != -1) {
                            fvbVar.setText(fi6.M0(2131746513, null));
                            break;
                        } else {
                            fvbVar.setText("");
                            break;
                        }
                    } else {
                        fvbVar.setText(fi6.M0(2131747544, null));
                        break;
                    }
                } else {
                    fvbVar.setText(fi6.M0(2131746280, null));
                    break;
                }
                break;
            case 3:
                vub vubVar = (vub) view;
                String p2 = mx7.p(j2, j, false);
                i3 = ((e) b49Var).currentAccount;
                SharedPreferences sharedPreferences2 = ij7.s1(i3).Z3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? a37.g("color_", p2, sharedPreferences2, -16776961) : ri3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (vub.f[i9] == g6) {
                            g6 = vub.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                vubVar.b(g6, fi6.M0(2131747545, null), false);
                break;
            case 4:
                hb9 hb9Var = (hb9) view;
                i4 = ((e) b49Var).currentAccount;
                SharedPreferences sharedPreferences3 = ij7.s1(i4).Z3;
                int g7 = a37.g("popup_", mx7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(ri3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != b49Var.N) {
                    if (i == b49Var.O) {
                        hb9Var.c(fi6.M0(2131746742, null), g7 == 2, false);
                        hb9Var.setTag(2);
                        break;
                    }
                } else {
                    hb9Var.c(fi6.M0(2131746741, null), g7 == 1, true);
                    hb9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                skc skcVar = (skc) view;
                if (ri3.D(j2)) {
                    i6 = ((e) b49Var).currentAccount;
                    M0 = ij7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) b49Var).currentAccount;
                    M0 = ij7.s1(i5).M0(Long.valueOf(-j2));
                }
                skcVar.a(null, M0);
                break;
            case 6:
                wla wlaVar = (wla) view;
                boolean z = i > 0;
                r11 = i < b49Var.a0 - 1;
                if (wlaVar.c != z || wlaVar.d != r11) {
                    wlaVar.c = z;
                    wlaVar.d = r11;
                    int i10 = wlaVar.b;
                    if (i10 != 0) {
                        wlaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        wlaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                tub tubVar = (tub) view;
                i7 = ((e) b49Var).currentAccount;
                SharedPreferences sharedPreferences4 = ij7.s1(i7).Z3;
                if (i != b49Var.F) {
                    if (i != b49Var.G) {
                        if (i == b49Var.Q) {
                            String j4 = o40.j("stories_", mx7.p(j2, j, false));
                            if (b49Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            tubVar.f(fi6.M0(2131744304, null), sharedPreferences4.getBoolean(j4, r12), true);
                            break;
                        }
                    } else {
                        String p3 = mx7.p(j2, j, false);
                        tubVar.f(fi6.M0(2131748255, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    tubVar.f(fi6.M0(2131747566, null), b49Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View tl5Var;
        rxb rxbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                tl5Var = new tl5(context, rxbVar);
                xyb.h(vxb.X5, rxbVar, tl5Var);
                break;
            case 1:
                tl5Var = new nwb(0, rxbVar, context);
                xyb.h(vxb.X5, rxbVar, tl5Var);
                break;
            case 2:
                tl5Var = new fvb(context, rxbVar);
                break;
            case 3:
                tl5Var = new vub(context, rxbVar);
                xyb.h(vxb.X5, rxbVar, tl5Var);
                break;
            case 4:
                tl5Var = new hb9(context, rxbVar);
                xyb.h(vxb.X5, rxbVar, tl5Var);
                break;
            case 5:
                tl5Var = new skc(context, rxbVar);
                xyb.h(vxb.X5, rxbVar, tl5Var);
                break;
            case 6:
                tl5Var = new wla(context, (ms9) null);
                break;
            default:
                tl5Var = new tub(context, rxbVar);
                xyb.h(vxb.X5, rxbVar, tl5Var);
                break;
        }
        return a37.h(tl5Var, tl5Var, -1, -2);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        int i = bh9Var.f;
        View view = bh9Var.a;
        b49 b49Var = this.d;
        if (i == 0) {
            ((tl5) view).a(null, b49Var.r);
            return;
        }
        if (i == 1) {
            nwb nwbVar = (nwb) view;
            if (bh9Var.b() == b49Var.Y) {
                nwbVar.a(null, true);
                return;
            } else {
                nwbVar.a(null, b49Var.r);
                return;
            }
        }
        if (i == 2) {
            ((fvb) view).c(null, b49Var.r);
            return;
        }
        if (i == 3) {
            ((vub) view).a(null, b49Var.r);
            return;
        }
        if (i == 4) {
            ((hb9) view).b(null, b49Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        tub tubVar = (tub) view;
        if (bh9Var.b() == b49Var.G) {
            tubVar.e(null, b49Var.r);
        } else if (bh9Var.b() == b49Var.Q) {
            tubVar.e(null, b49Var.r);
        } else {
            tubVar.e(null, true);
        }
    }
}
